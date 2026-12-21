package com.mooscles.updates

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.mooscles.ui.UpdateNotice
import com.mooscles.ui.UpdatePhase
import com.mooscles.ui.UpdateProblem
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONObject

val Context.updateStore by preferencesDataStore(name = "app_updates")

/** Separate from training preferences and Room: update cleanup never touches workout data. */
data class UpdateSnapshot(
    val automatic: Boolean = true, val wifiOnly: Boolean = true, val prereleases: Boolean = false,
    val phase: UpdatePhase = UpdatePhase.IDLE, val available: AvailableUpdate? = null,
    val checkedAt: Long = 0, val attemptedAt: Long = 0, val retryAt: Long = 0,
    val checkFailures: Int = 0, val cache: ReleaseCache = ReleaseCache(),
    val downloadedBytes: Long = 0, val generation: Long = 0, val cancelledVersion: Long = 0,
    val sessionId: Int = -1, val pendingActionUri: String? = null,
    val sourcePermissionPending: Boolean = false, val installAttemptedVersion: Long = 0,
    val lastInstalledVersion: Long = 0, val notice: UpdateNotice? = null,
)

class UpdateStore(private val store: DataStore<Preferences>) {
    private val key = stringPreferencesKey("state_v1")
    val flow = store.data.map { decode(it[key]) }.catch {
        emit(UpdateSnapshot(phase = UpdatePhase.FAILED,
            notice = UpdateNotice.SettingsUnreadable))
    }
    suspend fun snapshot() = flow.first()
    suspend fun change(transform: (UpdateSnapshot) -> UpdateSnapshot): UpdateSnapshot {
        var result = UpdateSnapshot()
        store.edit { values -> result = transform(decode(values[key])); values[key] = encode(result) }
        return result
    }

    companion object {
        fun encode(s: UpdateSnapshot): String = JSONObject().apply {
            put("automatic", s.automatic); put("wifiOnly", s.wifiOnly); put("prereleases", s.prereleases)
            put("phase", s.phase.name); put("available", s.available?.let(UpdateJson::encodeAvailable))
            put("checkedAt", s.checkedAt); put("attemptedAt", s.attemptedAt); put("retryAt", s.retryAt)
            put("checkFailures", s.checkFailures); put("cache", s.cache.toJson())
            put("downloadedBytes", s.downloadedBytes); put("generation", s.generation)
            put("cancelledVersion", s.cancelledVersion); put("sessionId", s.sessionId)
            put("pendingActionUri", s.pendingActionUri); put("sourcePermissionPending", s.sourcePermissionPending)
            put("installAttemptedVersion", s.installAttemptedVersion); put("lastInstalledVersion", s.lastInstalledVersion)
            put("notice", s.notice?.let(::encodeNotice))
        }.toString()

        fun decode(text: String?): UpdateSnapshot {
            if (text == null) return UpdateSnapshot()
            return try {
                val j = JSONObject(text)
                UpdateSnapshot(
                    automatic = j.optBoolean("automatic", true), wifiOnly = j.optBoolean("wifiOnly", true),
                    prereleases = j.optBoolean("prereleases", false),
                    phase = runCatching { UpdatePhase.valueOf(j.optString("phase", "IDLE")) }.getOrDefault(UpdatePhase.IDLE),
                    available = UpdateJson.decodeAvailable(j.optString("available")),
                    checkedAt = j.optLong("checkedAt"), attemptedAt = j.optLong("attemptedAt"), retryAt = j.optLong("retryAt"),
                    checkFailures = j.optInt("checkFailures"), cache = ReleaseCache.fromJson(j.optString("cache")),
                    downloadedBytes = j.optLong("downloadedBytes"), generation = j.optLong("generation"),
                    cancelledVersion = j.optLong("cancelledVersion"), sessionId = j.optInt("sessionId", -1),
                    pendingActionUri = j.optString("pendingActionUri").takeIf { it.isNotBlank() },
                    sourcePermissionPending = j.optBoolean("sourcePermissionPending"),
                    installAttemptedVersion = j.optLong("installAttemptedVersion"), lastInstalledVersion = j.optLong("lastInstalledVersion"),
                    // Builds up to 46 saved an English "message" instead; it is not read.
                    notice = decodeNotice(j.optJSONObject("notice")),
                )
            } catch (_: Exception) {
                UpdateSnapshot(phase = UpdatePhase.FAILED, notice = UpdateNotice.StateUnreadable)
            }
        }

        /** The codes on disk for the notices without arguments. Saved data: add to them, never rename one. */
        private val PLAIN_NOTICES: Map<String, UpdateNotice> = mapOf(
            "PERMISSION_NOT_ENABLED" to UpdateNotice.PermissionNotEnabled,
            "READY_FOR_APPROVAL" to UpdateNotice.ReadyForApproval,
            "READY_WORKOUT_SAVED" to UpdateNotice.ReadyWorkoutSaved,
            "CHECK_JUST_RAN" to UpdateNotice.CheckJustRan,
            "CHECK_QUEUED" to UpdateNotice.CheckQueued,
            "CHECKING" to UpdateNotice.Checking,
            "NO_COMPATIBLE_UPDATE" to UpdateNotice.NoCompatibleUpdate,
            "UP_TO_DATE" to UpdateNotice.UpToDate,
            "WAITING_FOR_WIFI" to UpdateNotice.WaitingForWifi,
            "DOWNLOAD_QUEUED" to UpdateNotice.DownloadQueued,
            "DOWNLOADING" to UpdateNotice.Downloading,
            "VERIFYING" to UpdateNotice.Verifying,
            "VERIFIED" to UpdateNotice.Verified,
            "DOWNLOAD_RETRYING" to UpdateNotice.DownloadRetrying,
            "CANCELLED" to UpdateNotice.Cancelled,
            "AUTO_DOWNLOAD_PAUSED" to UpdateNotice.AutoDownloadPaused,
            "ALLOW_INSTALLS" to UpdateNotice.AllowInstalls,
            "WAITING_FOR_CONFIRMATION" to UpdateNotice.WaitingForConfirmation,
            "CONFIRMATION_CLOSED" to UpdateNotice.ConfirmationClosed,
            "DEFERRED" to UpdateNotice.Deferred,
            "APK_MISSING" to UpdateNotice.ApkMissing,
            "READY_ALLOW_WHEN_ASKED" to UpdateNotice.ReadyAllowWhenAsked,
            "INSTALLING" to UpdateNotice.Installing,
            "READY_FINISH_WORKOUT" to UpdateNotice.ReadyFinishWorkout,
            "INSTALLED" to UpdateNotice.Installed,
            "INSTALL_CANCELLED" to UpdateNotice.InstallCancelled,
            "PREVIOUS_INSTALL_INCOMPLETE" to UpdateNotice.PreviousInstallIncomplete,
            "SETTINGS_UNREADABLE" to UpdateNotice.SettingsUnreadable,
            "STATE_UNREADABLE" to UpdateNotice.StateUnreadable,
        )
        private val PLAIN_CODES = PLAIN_NOTICES.entries.associate { (code, notice) -> notice to code }

        private fun encodeNotice(notice: UpdateNotice): JSONObject = when (notice) {
            is UpdateNotice.ChecksPaused -> coded("CHECKS_PAUSED").put("until", notice.untilMillis)
            is UpdateNotice.Available -> coded("AVAILABLE").put("version", notice.versionName)
            is UpdateNotice.UpdatedTo -> coded("UPDATED_TO").put("version", notice.versionName)
            is UpdateNotice.CheckFailed -> coded("CHECK_FAILED").put("problem", notice.problem.name)
            is UpdateNotice.DownloadFailed -> coded("DOWNLOAD_FAILED").put("problem", notice.problem.name)
            is UpdateNotice.InstallStartFailed -> coded("INSTALL_START_FAILED").put("problem", notice.problem.name)
            is UpdateNotice.InstallFailed -> coded("INSTALL_FAILED").put("problem", notice.problem.name)
            is UpdateNotice.UpdaterFailed -> coded("UPDATER_FAILED").put("problem", notice.problem.name)
            else -> coded(PLAIN_CODES[notice])
        }

        private fun coded(code: String?) = JSONObject().put("code", code)

        /** Null for a code this build does not know or a notice whose argument is missing; the rest of the state stays. */
        private fun decodeNotice(json: JSONObject?): UpdateNotice? {
            if (json == null) return null
            val until = json.optLong("until").takeIf { it > 0 }
            val version = json.optString("version").takeIf { it.isNotBlank() }
            val problem = json.optString("problem").takeIf { it.isNotBlank() }
                ?.let { name -> UpdateProblem.entries.firstOrNull { it.name == name } ?: UpdateProblem.UNKNOWN }
            return when (val code = json.optString("code")) {
                "CHECKS_PAUSED" -> until?.let(UpdateNotice::ChecksPaused)
                "AVAILABLE" -> version?.let(UpdateNotice::Available)
                "UPDATED_TO" -> version?.let(UpdateNotice::UpdatedTo)
                "CHECK_FAILED" -> problem?.let(UpdateNotice::CheckFailed)
                "DOWNLOAD_FAILED" -> problem?.let(UpdateNotice::DownloadFailed)
                "INSTALL_START_FAILED" -> problem?.let(UpdateNotice::InstallStartFailed)
                "INSTALL_FAILED" -> problem?.let(UpdateNotice::InstallFailed)
                "UPDATER_FAILED" -> problem?.let(UpdateNotice::UpdaterFailed)
                else -> PLAIN_NOTICES[code]
            }
        }
    }
}

object UpdatePolicy {
    const val FOREGROUND_INTERVAL = 60 * 60 * 1000L
    const val MANUAL_INTERVAL = 30 * 1000L
    fun canCheck(state: UpdateSnapshot, manual: Boolean, now: Long): Boolean =
        now >= state.retryAt && (state.attemptedAt == 0L || now - state.attemptedAt >=
            if (manual) MANUAL_INTERVAL else FOREGROUND_INTERVAL)

    fun retryDelay(failures: Int): Long = (60_000L * (1L shl failures.coerceIn(0, 8))).coerceAtMost(6 * 60 * 60_000L)
    fun restTimerBusy(timer: com.mooscles.timer.RestTimerState, now: Long): Boolean =
        timer.paused || timer.running && timer.remaining(now) > 0
}
