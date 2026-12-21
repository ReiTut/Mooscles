package com.mooscles.updates

import android.content.Context
import android.content.Intent
import android.content.pm.PackageInstaller
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import androidx.work.*
import com.mooscles.BuildConfig
import com.mooscles.ui.UpdateNotice
import com.mooscles.ui.UpdatePhase
import com.mooscles.ui.UpdateProblem
import com.mooscles.ui.UpdateUi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

/** Coordinates durable work. Only installation takes the same gate as new training activity. */
class UpdateManager(
    private val context: Context,
    private val trainingGate: Mutex,
    private val trainingBusy: suspend () -> Boolean,
    val store: UpdateStore = UpdateStore(context.updateStore),
    private val client: ReleaseClient = ReleaseClient(),
    /** False in the side-by-side `preview` build: it never checks, downloads or installs anything. */
    private val enabled: Boolean = BuildConfig.UPDATER_ENABLED,
    private val now: () -> Long = System::currentTimeMillis,
) : UpdateCoordinator {
    private val checkGate = Mutex()
    private val installGate = Mutex()
    private val downloadGate = Mutex()
    // Returning from a system screen runs onForeground twice at once (activity result and onResume);
    // one reconcile holding installGate would make the other's attemptInstall give up silently.
    private val foregroundGate = Mutex()
    private val installer = UpdateInstaller(context)
    private val notifications = UpdateNotifications(context)
    private val work get() = WorkManager.getInstance(context)
    private val directory get() = File(context.filesDir, "updates").also { it.mkdirs() }
    private fun apkFile(code: Long) = File(directory, "update-$code.apk")

    override val ui = store.flow.map { s ->
        val installed = installedVersion(context)
        UpdateUi(
            installedVersionName = installed.second, installedVersionCode = installed.first,
            lastCheckedAt = s.checkedAt.takeIf { it > 0 },
            automaticUpdates = s.automatic, wifiOnly = s.wifiOnly, includePrereleases = s.prereleases, phase = s.phase,
            availableVersionName = s.available?.metadata?.versionName, availableVersionCode = s.available?.metadata?.versionCode,
            releaseNotes = s.available?.releaseNotes.orEmpty(), releaseNotesUnavailable = s.available?.notesUnavailable ?: false,
            downloadedBytes = s.downloadedBytes, totalBytes = s.available?.metadata?.apkSize ?: 0, notice = s.notice,
            verifiedApkReady = s.available?.metadata?.let { apkFile(it.versionCode).let { file -> file.isFile && file.length() == it.apkSize } } ?: false)
    }.flowOn(Dispatchers.IO)

    suspend fun onForeground() = withContext(Dispatchers.IO) { foregroundGate.withLock {
        if (!enabled) return@withContext
        try {
            reconcile()
            schedulePeriodic()
            val state = store.snapshot()
            if (state.sourcePermissionPending) {
                store.change { it.copy(sourcePermissionPending = false) }
                if (installer.canRequestInstalls()) attemptInstall(userInitiated = true)
                else store.change { it.copy(phase = UpdatePhase.PERMISSION_REQUIRED,
                    notice = UpdateNotice.PermissionNotEnabled) }
            } else if (state.phase in setOf(UpdatePhase.READY, UpdatePhase.DEFERRED)) {
                onTrainingChanged()
            }
            val current = store.snapshot()
            if (current.phase in setOf(UpdatePhase.DOWNLOADING, UpdatePhase.WAITING_FOR_WIFI, UpdatePhase.VERIFYING)) enqueueDownload()
            requestCheck(manual = false)
        } catch (e: Exception) { if (e is CancellationException) throw e; report(e) }
    } }

    override suspend fun onTrainingChanged() {
        if (!enabled) return
        val state = store.snapshot()
        if (state.phase == UpdatePhase.DEFERRED && !trainingBusy()) {
            store.change { if (it.phase == UpdatePhase.DEFERRED) it.copy(
                phase = if (it.pendingActionUri != null) UpdatePhase.APPROVAL_REQUIRED else UpdatePhase.READY,
                notice = if (it.pendingActionUri != null) UpdateNotice.ReadyForApproval else UpdateNotice.ReadyWorkoutSaved) else it }
        }
        if (store.snapshot().phase in setOf(UpdatePhase.READY, UpdatePhase.DEFERRED)) attemptInstall(false)
    }

    override suspend fun assertTrainingMayStart() {
        if (store.snapshot().phase == UpdatePhase.INSTALLING) throw TrainingBlockedException("An update is being installed. Training will be available again shortly.")
    }

    private fun schedulePeriodic() {
        val request = PeriodicWorkRequestBuilder<UpdateCheckWorker>(6, TimeUnit.HOURS)
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.MINUTES).build()
        work.enqueueUniquePeriodicWork(PERIODIC_WORK, ExistingPeriodicWorkPolicy.KEEP, request)
    }

    override suspend fun requestCheck(manual: Boolean) {
        if (!enabled) return
        val s = store.snapshot()
        if (!UpdatePolicy.canCheck(s, manual, now())) {
            if (manual) store.change { it.copy(notice = if (now() < it.retryAt) UpdateNotice.ChecksPaused(it.retryAt) else UpdateNotice.CheckJustRan) }
            return
        }
        val request = OneTimeWorkRequestBuilder<UpdateCheckWorker>()
            .setInputData(workDataOf("manual" to manual))
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.MINUTES).build()
        work.enqueueUniqueWork(CHECK_WORK, ExistingWorkPolicy.KEEP, request)
        if (manual) store.change { it.copy(notice = UpdateNotice.CheckQueued) }
    }

    /** Foreground, periodic and manual work share one gate and the persisted throttle. */
    suspend fun check(manual: Boolean): Boolean = withContext(Dispatchers.IO) {
        if (!enabled) return@withContext false
        if (!checkGate.tryLock()) return@withContext false
        try {
            val old = store.snapshot()
            if (!UpdatePolicy.canCheck(old, manual, now())) return@withContext now() < old.retryAt
            store.change { it.copy(attemptedAt = now(), phase = if (it.available == null) UpdatePhase.CHECKING else it.phase, notice = UpdateNotice.Checking) }
            val installed = installedVersion(context).first
            val result = client.check(context.packageName, installed, Build.VERSION.SDK_INT, old.prereleases, old.cache)
            val current = store.snapshot()
            // A channel change or cancellation during a request must not restore the old selection.
            if (current.prereleases != old.prereleases) return@withContext false
            val candidate = result.available
            val changed = candidate?.metadata?.versionCode != current.available?.metadata?.versionCode ||
                candidate?.metadata?.sha256 != current.available?.metadata?.sha256
            val protected = current.phase in BUSY_PHASES || current.sessionId >= 0
            val saved = store.change { s ->
                if (s.prereleases != old.prereleases) return@change s
                s.copy(checkedAt = now(), checkFailures = 0, retryAt = 0, cache = result.cache,
                    available = if (protected) s.available else candidate,
                    phase = if (protected || !changed && s.available != null) s.phase else if (candidate != null) UpdatePhase.AVAILABLE else UpdatePhase.IDLE,
                    generation = if (changed && !protected) s.generation + 1 else s.generation,
                    downloadedBytes = if (changed && !protected) 0 else s.downloadedBytes,
                    notice = when {
                        protected -> s.notice
                        candidate != null -> if (!changed && s.phase == UpdatePhase.CANCELLED) s.notice else UpdateNotice.Available(candidate.metadata.versionName)
                        result.diagnostics.isNotEmpty() -> UpdateNotice.NoCompatibleUpdate
                        else -> UpdateNotice.UpToDate
                    })
            }
            if (saved.automatic && saved.available != null && saved.cancelledVersion != saved.available.metadata.versionCode &&
                saved.phase == UpdatePhase.AVAILABLE) enqueueDownload()
            false
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            val problem = problemOf("The update check failed", e, network = true)
            store.change { s ->
                val failures = s.checkFailures + 1
                s.copy(checkFailures = failures,
                    retryAt = maxOf((e as? ReleaseCheckException)?.retryAtMillis ?: 0L, now() + UpdatePolicy.retryDelay(failures - 1)),
                    phase = if (s.available == null) UpdatePhase.FAILED else s.phase,
                    notice = UpdateNotice.CheckFailed(problem))
            }
            true
        } finally { checkGate.unlock() }
    }

    override suspend fun setAutomatic(enabled: Boolean) {
        store.change { it.copy(automatic = enabled) }
        if (!enabled && store.snapshot().phase in DOWNLOAD_PHASES) cancelDownload(markCancelled = false)
        else if (enabled) {
            val s = store.change { it.copy(cancelledVersion = 0) }
            if (s.available != null && s.phase in setOf(UpdatePhase.AVAILABLE, UpdatePhase.CANCELLED, UpdatePhase.FAILED)) enqueueDownload(manual = true)
            else if (s.phase in setOf(UpdatePhase.READY, UpdatePhase.DEFERRED)) attemptInstall(false)
        }
    }

    override suspend fun setWifiOnly(enabled: Boolean) {
        val previous = store.change { it.copy(wifiOnly = enabled) }
        if (previous.phase in DOWNLOAD_PHASES) {
            cancelDownload(markCancelled = false)
            enqueueDownload(manual = true)
        }
    }

    override suspend fun setPrereleases(enabled: Boolean) {
        installGate.withLock {
            if (store.snapshot().phase == UpdatePhase.INSTALLING) return
            cancelDownloadLocked(markCancelled = false)
            store.change { it.copy(prereleases = enabled, available = null, checkedAt = 0, attemptedAt = 0,
                phase = UpdatePhase.IDLE, pendingActionUri = null, sessionId = -1, installAttemptedVersion = 0) }
        }
        requestCheck(true)
    }

    override suspend fun enqueueDownload(manual: Boolean) {
        if (!enabled) return
        val state = store.snapshot()
        val candidate = state.available ?: return
        if (candidate.metadata.versionCode <= installedVersion(context).first) { reconcile(); return }
        if (state.phase in setOf(UpdatePhase.READY, UpdatePhase.DEFERRED, UpdatePhase.APPROVAL_REQUIRED, UpdatePhase.PERMISSION_REQUIRED, UpdatePhase.INSTALLING)) return
        if (!manual && state.cancelledVersion == candidate.metadata.versionCode) return
        val updated = store.change { s ->
            s.copy(phase = if (s.phase in setOf(UpdatePhase.DOWNLOADING, UpdatePhase.VERIFYING)) s.phase
                else if (s.wifiOnly) UpdatePhase.WAITING_FOR_WIFI else UpdatePhase.DOWNLOADING,
                cancelledVersion = if (manual) 0 else s.cancelledVersion,
                notice = if (s.phase in setOf(UpdatePhase.DOWNLOADING, UpdatePhase.VERIFYING)) s.notice
                    else if (s.wifiOnly) UpdateNotice.WaitingForWifi else UpdateNotice.DownloadQueued)
        }
        val request = OneTimeWorkRequestBuilder<UpdateDownloadWorker>()
            .setInputData(workDataOf("generation" to updated.generation))
            .setConstraints(Constraints.Builder().setRequiredNetworkType(if (updated.wifiOnly) NetworkType.UNMETERED else NetworkType.CONNECTED).build())
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS).build()
        work.enqueueUniqueWork(DOWNLOAD_WORK, ExistingWorkPolicy.KEEP, request)
    }

    suspend fun download(runAttempt: Int, expectedGeneration: Long): Boolean = withContext(Dispatchers.IO) {
        if (!enabled) return@withContext false
        downloadGate.withLock {
            val initial = store.snapshot()
            currentCoroutineContext().ensureActive()
            if (initial.generation != expectedGeneration || initial.phase !in DOWNLOAD_PHASES) return@withLock false
            val candidate = initial.available ?: return@withLock false
            if (initial.cancelledVersion == candidate.metadata.versionCode) return@withLock false
            if (initial.wifiOnly && !onWifi()) {
                store.change { it.copy(phase = UpdatePhase.WAITING_FOR_WIFI) }
                return@withLock true
            }
            val generation = initial.generation
            val partial = File(directory, "update-${candidate.metadata.versionCode}-$generation.part")
            val destination = apkFile(candidate.metadata.versionCode)
            fun stillCurrent(s: UpdateSnapshot) = s.generation == generation && s.available == candidate && s.cancelledVersion != candidate.metadata.versionCode
            try {
                store.change { if (stillCurrent(it)) it.copy(phase = UpdatePhase.DOWNLOADING, downloadedBytes = 0, notice = UpdateNotice.Downloading) else it }
                ApkDownload().download(candidate, partial) { bytes ->
                    if (!stillCurrent(store.snapshot())) throw CancellationException("Update was cancelled or changed")
                    store.change { if (stillCurrent(it)) it.copy(downloadedBytes = bytes) else it }
                }
                currentCoroutineContext().ensureActive()
                if (!stillCurrent(store.snapshot())) throw CancellationException("Update selection changed")
                store.change { if (stillCurrent(it)) it.copy(phase = UpdatePhase.VERIFYING, notice = UpdateNotice.Verifying) else it }
                ApkVerifier(context).verify(partial, candidate.metadata)
                currentCoroutineContext().ensureActive()
                if (!stillCurrent(store.snapshot())) throw CancellationException("Update selection changed")
                if (destination.exists() && !destination.delete()) throw ApkDownloadException(UpdateProblem.NOT_ENOUGH_STORAGE, "Cannot replace the old update file.")
                if (!partial.renameTo(destination)) throw ApkDownloadException(UpdateProblem.NOT_ENOUGH_STORAGE, "Cannot save the verified update.")
                val ready = store.change { if (stillCurrent(it)) it.copy(phase = UpdatePhase.READY, downloadedBytes = candidate.metadata.apkSize,
                    notice = UpdateNotice.Verified) else it }
                if (stillCurrent(ready) && ready.phase == UpdatePhase.READY) {
                    notifications.ready(candidate.metadata.versionName)
                    attemptInstall(false)
                }
                false
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                val retry = e is IOException && runAttempt < 4
                val problem = problemOf("The update download failed", e, network = true)
                store.change { if (stillCurrent(it)) it.copy(phase = if (retry) UpdatePhase.DOWNLOADING else UpdatePhase.FAILED,
                    notice = if (retry) UpdateNotice.DownloadRetrying else UpdateNotice.DownloadFailed(problem)) else it }
                retry
            } finally { partial.delete() }
        }
    }

    override suspend fun cancelDownload(markCancelled: Boolean) = installGate.withLock { cancelDownloadLocked(markCancelled) }

    private suspend fun cancelDownloadLocked(markCancelled: Boolean) {
        val old = store.snapshot()
        if (old.phase == UpdatePhase.INSTALLING) return
        withContext(Dispatchers.IO) { work.cancelUniqueWork(DOWNLOAD_WORK).result.get(10, TimeUnit.SECONDS) }
        installer.abandon(old.sessionId)
        store.change { it.copy(generation = it.generation + 1, phase = UpdatePhase.CANCELLED,
            cancelledVersion = if (markCancelled) it.available?.metadata?.versionCode ?: 0 else 0,
            sessionId = -1, pendingActionUri = null, sourcePermissionPending = false,
            installAttemptedVersion = if (markCancelled) it.available?.metadata?.versionCode ?: 0 else it.installAttemptedVersion,
            notice = if (markCancelled) UpdateNotice.Cancelled else UpdateNotice.AutoDownloadPaused) }
        notifications.clear()
    }

    /** User gesture only. Returns a system Settings/approval activity; never opens it itself. */
    suspend fun requestInstall(): Intent? = withContext(Dispatchers.IO) {
        if (!enabled) return@withContext null
        installGate.withLock {
            if (trainingBusy()) { defer(); return@withContext null }
            val s = store.snapshot()
            if (s.available == null || s.phase == UpdatePhase.INSTALLING || s.sourcePermissionPending) return@withContext null
            if (!installer.canRequestInstalls()) {
                store.change { it.copy(phase = UpdatePhase.PERMISSION_REQUIRED, sourcePermissionPending = true,
                    notice = UpdateNotice.AllowInstalls) }
                return@withContext installer.sourcePermissionIntent()
            }
            if (s.pendingActionUri != null) {
                val intent = installer.pendingIntentForApproval(s.pendingActionUri)
                if (intent != null) {
                    trainingGate.withLock {
                        if (trainingBusy()) { defer(); return@withContext null }
                        store.change { it.copy(phase = UpdatePhase.INSTALLING, notice = UpdateNotice.WaitingForConfirmation) }
                    }
                    return@withContext intent
                }
                installer.abandon(s.sessionId)
                store.change { it.copy(sessionId = -1, pendingActionUri = null, phase = UpdatePhase.READY) }
            }
        }
        attemptInstall(userInitiated = true)
        null
    }

    suspend fun approvalReturned(cancelled: Boolean) {
        val s = store.snapshot()
        if (cancelled && s.phase == UpdatePhase.INSTALLING && s.pendingActionUri != null) {
            store.change { it.copy(phase = UpdatePhase.APPROVAL_REQUIRED,
                notice = UpdateNotice.ConfirmationClosed) }
        }
        onForeground()
    }

    private suspend fun defer() = store.change { it.copy(phase = UpdatePhase.DEFERRED,
        notice = UpdateNotice.Deferred) }

    private suspend fun attemptInstall(userInitiated: Boolean) = withContext(Dispatchers.IO) {
        if (!enabled) return@withContext
        // A user's install waits: the holder may be an Install tap that backed off on the pending permission.
        if (userInitiated) installGate.lock() else if (!installGate.tryLock()) return@withContext
        var preparedSession = -1
        try {
            trainingGate.withLock {
                val s = store.snapshot()
                val candidate = s.available ?: return@withLock
                if (s.phase == UpdatePhase.INSTALLING || s.pendingActionUri != null) return@withLock
                if (!userInitiated && (!s.automatic || s.installAttemptedVersion == candidate.metadata.versionCode || s.cancelledVersion == candidate.metadata.versionCode)) return@withLock
                if (trainingBusy()) { defer(); return@withLock }
                val file = apkFile(candidate.metadata.versionCode)
                if (!file.exists()) {
                    store.change { it.copy(phase = UpdatePhase.FAILED, notice = UpdateNotice.ApkMissing) }
                    return@withLock
                }
                if (!installer.canRequestInstalls()) {
                    store.change { it.copy(phase = UpdatePhase.PERMISSION_REQUIRED,
                        notice = UpdateNotice.ReadyAllowWhenAsked) }
                    notifications.ready(candidate.metadata.versionName)
                    return@withLock
                }
                store.change { it.copy(phase = UpdatePhase.INSTALLING, installAttemptedVersion = candidate.metadata.versionCode,
                    notice = UpdateNotice.Installing) }
                val session = installer.prepare(file, candidate.metadata)
                preparedSession = session
                store.change { it.copy(sessionId = session) }
                installer.commit(session)
            }
        } catch (e: Exception) {
            val problem = problemOf("The installation could not start", e, network = false)
            withContext(NonCancellable) {
                val s = store.snapshot(); installer.abandon(preparedSession); installer.abandon(s.sessionId)
                store.change { it.copy(phase = UpdatePhase.FAILED, sessionId = -1, notice = UpdateNotice.InstallStartFailed(problem)) }
            }
            if (e is CancellationException) throw e
        } finally { installGate.unlock() }
    }

    suspend fun onInstallerResult(sessionId: Int, status: Int, message: String?, pendingIntentUri: String?) {
        installGate.withLock {
        val current = store.snapshot()
        if (sessionId != current.sessionId) return
        when (val outcome = InstallOutcomePolicy.fromStatus(status, pendingIntentUri)) {
            is InstallOutcome.ApprovalRequired -> {
                val busy = trainingBusy()
                store.change { it.copy(phase = if (busy) UpdatePhase.DEFERRED else UpdatePhase.APPROVAL_REQUIRED,
                    pendingActionUri = outcome.intentUri,
                    notice = if (busy) UpdateNotice.ReadyFinishWorkout else UpdateNotice.ReadyForApproval) }
                notifications.ready(current.available?.metadata?.versionName.orEmpty())
            }
            InstallOutcome.Succeeded -> {
                store.change { it.copy(phase = UpdatePhase.SUCCEEDED, pendingActionUri = null, sessionId = -1,
                    sourcePermissionPending = false, notice = UpdateNotice.Installed) }
            }
            InstallOutcome.Cancelled -> store.change { it.copy(phase = UpdatePhase.CANCELLED,
                cancelledVersion = it.available?.metadata?.versionCode ?: 0,
                sessionId = -1, pendingActionUri = null, notice = UpdateNotice.InstallCancelled) }
            is InstallOutcome.Failed -> {
                android.util.Log.w(TAG, "The installation failed with status $status: $message")
                store.change { it.copy(phase = UpdatePhase.FAILED,
                    sessionId = -1, pendingActionUri = null, notice = UpdateNotice.InstallFailed(outcome.problem)) }
            }
        }
        }
        if (status == PackageInstaller.STATUS_SUCCESS) reconcile()
    }

    /** Invoked on startup and MY_PACKAGE_REPLACED; only updater files/state are cleaned. */
    suspend fun reconcile() = withContext(Dispatchers.IO) { installGate.withLock {
        val installed = installedVersion(context).first
        val s = store.snapshot()
        installer.abandonUnsealedSessionsExcept(s.sessionId)
        val completed = (s.lastInstalledVersion > 0 && installed > s.lastInstalledVersion) ||
            (s.available != null && installed >= s.available.metadata.versionCode)
        if (completed) {
            installer.abandon(s.sessionId)
            store.change { it.copy(phase = UpdatePhase.SUCCEEDED, available = null, downloadedBytes = 0,
                sessionId = -1, pendingActionUri = null, sourcePermissionPending = false, installAttemptedVersion = 0,
                cancelledVersion = 0, lastInstalledVersion = installed, generation = it.generation + 1,
                notice = UpdateNotice.UpdatedTo(installedVersion(context).second)) }
            directory.listFiles()?.forEach { it.delete() }
            notifications.clear()
        } else {
            store.change { it.copy(lastInstalledVersion = installed,
                phase = if (it.phase == UpdatePhase.CHECKING) if (it.available == null) UpdatePhase.IDLE else UpdatePhase.AVAILABLE else it.phase) }
            if (s.phase == UpdatePhase.INSTALLING && s.sessionId < 0 || s.sessionId >= 0 && installer.sessionSealed(s.sessionId) != true) {
                installer.abandon(s.sessionId)
                store.change { it.copy(sessionId = -1, pendingActionUri = null, phase = UpdatePhase.FAILED,
                    notice = UpdateNotice.PreviousInstallIncomplete) }
            }
            val keep = s.available?.metadata?.versionCode
            directory.listFiles()?.filter { it.name != "update-$keep.apk" && !it.name.startsWith("update-$keep-") }?.forEach { it.delete() }
        }
    } }

    private fun onWifi(): Boolean {
        val manager = context.getSystemService(ConnectivityManager::class.java)
        val capabilities = manager.getNetworkCapabilities(manager.activeNetwork) ?: return false
        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
    }

    /** The screen only gets the reason, so the raw text goes to the log, once per failure. */
    private fun problemOf(what: String, error: Exception, network: Boolean): UpdateProblem {
        // The message goes in the line too: Log drops the trace of an unknown host.
        android.util.Log.w(TAG, "$what: ${error.message}", error)
        return UpdateProblems.from(error, network)
    }

    private suspend fun report(error: Exception) {
        val problem = problemOf("The updater failed on returning to the app", error, network = false)
        try { store.change { it.copy(notice = UpdateNotice.UpdaterFailed(problem)) } }
        catch (failure: Exception) {
            if (failure is CancellationException) throw failure
            android.util.Log.w(TAG, "Update storage is unavailable", failure)
        }
    }

    companion object {
        private const val TAG = "MoosclesUpdater"
        const val PERIODIC_WORK = "mooscles-update-periodic"
        const val CHECK_WORK = "mooscles-update-check"
        const val DOWNLOAD_WORK = "mooscles-update-download"
        private val DOWNLOAD_PHASES = setOf(UpdatePhase.DOWNLOADING, UpdatePhase.WAITING_FOR_WIFI, UpdatePhase.VERIFYING)
        private val BUSY_PHASES = DOWNLOAD_PHASES + setOf(UpdatePhase.READY, UpdatePhase.DEFERRED,
            UpdatePhase.PERMISSION_REQUIRED, UpdatePhase.APPROVAL_REQUIRED, UpdatePhase.INSTALLING)
        fun installedVersion(context: Context): Pair<Long, String> {
            @Suppress("DEPRECATION") val info = context.packageManager.getPackageInfo(context.packageName, 0)
            @Suppress("DEPRECATION") val code = if (Build.VERSION.SDK_INT >= 28) info.longVersionCode else info.versionCode.toLong()
            return code to (info.versionName ?: BuildConfig.VERSION_NAME)
        }
    }
}
