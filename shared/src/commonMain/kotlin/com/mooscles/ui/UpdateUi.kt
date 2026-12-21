package com.mooscles.ui

enum class UpdatePhase {
    IDLE, CHECKING, AVAILABLE, WAITING_FOR_WIFI, DOWNLOADING, VERIFYING,
    READY, DEFERRED, PERMISSION_REQUIRED, APPROVAL_REQUIRED, INSTALLING,
    SUCCEEDED, FAILED, CANCELLED,
}

/**
 * Why the updater could not go on, grouped by what the user can do about it. The exact cause stays in the
 * exception's message and in the log. The names are saved by `UpdateStore`: never rename one.
 */
enum class UpdateProblem {
    CONNECTION, RATE_LIMITED, GITHUB_UNAVAILABLE, RELEASES_UNAVAILABLE, INVALID_RELEASE_DATA,
    DOWNLOAD_INCOMPLETE, CHECKSUM_MISMATCH, SIGNING_MISMATCH, NOT_NEWER, NEEDS_NEWER_ANDROID,
    NOT_ENOUGH_STORAGE, ANDROID_REFUSED, UNKNOWN,
}

/**
 * What the updater last did or needs; the Settings screen has the words. Saved by `UpdateStore` under a code of its
 * own, so a new notice needs one there too.
 */
sealed interface UpdateNotice {
    data object PermissionNotEnabled : UpdateNotice
    data object ReadyForApproval : UpdateNotice
    data object ReadyWorkoutSaved : UpdateNotice
    data class ChecksPaused(val untilMillis: Long) : UpdateNotice
    data object CheckJustRan : UpdateNotice
    data object CheckQueued : UpdateNotice
    data object Checking : UpdateNotice
    data class Available(val versionName: String) : UpdateNotice
    data object NoCompatibleUpdate : UpdateNotice
    data object UpToDate : UpdateNotice
    data class CheckFailed(val problem: UpdateProblem) : UpdateNotice
    data object WaitingForWifi : UpdateNotice
    data object DownloadQueued : UpdateNotice
    data object Downloading : UpdateNotice
    data object Verifying : UpdateNotice
    data object Verified : UpdateNotice
    data object DownloadRetrying : UpdateNotice
    data class DownloadFailed(val problem: UpdateProblem) : UpdateNotice
    data object Cancelled : UpdateNotice
    data object AutoDownloadPaused : UpdateNotice
    data object AllowInstalls : UpdateNotice
    data object WaitingForConfirmation : UpdateNotice
    data object ConfirmationClosed : UpdateNotice
    data object Deferred : UpdateNotice
    data object ApkMissing : UpdateNotice
    data object ReadyAllowWhenAsked : UpdateNotice
    data object Installing : UpdateNotice
    data class InstallStartFailed(val problem: UpdateProblem) : UpdateNotice
    data object ReadyFinishWorkout : UpdateNotice
    data object Installed : UpdateNotice
    data object InstallCancelled : UpdateNotice
    data class InstallFailed(val problem: UpdateProblem) : UpdateNotice
    data class UpdatedTo(val versionName: String) : UpdateNotice
    data object PreviousInstallIncomplete : UpdateNotice
    data class UpdaterFailed(val problem: UpdateProblem) : UpdateNotice
    data object SettingsUnreadable : UpdateNotice
    data object StateUnreadable : UpdateNotice
}

/** Update presentation contains release information only, never workout or signing data. */
data class UpdateUi(
    val installedVersionName: String = "",
    val installedVersionCode: Long = 0,
    val lastCheckedAt: Long? = null,
    val automaticUpdates: Boolean = true,
    val wifiOnly: Boolean = true,
    val includePrereleases: Boolean = false,
    val phase: UpdatePhase = UpdatePhase.IDLE,
    val availableVersionName: String? = null,
    val availableVersionCode: Long? = null,
    val releaseNotes: String = "",
    /** GitHub's limit kept the notes from loading, so [releaseNotes] is empty. */
    val releaseNotesUnavailable: Boolean = false,
    val downloadedBytes: Long = 0,
    val totalBytes: Long = 0,
    val notice: UpdateNotice? = null,
    val verifiedApkReady: Boolean = false,
)

interface UpdateActions {
    fun checkForUpdates()
    fun setAutomaticUpdates(enabled: Boolean)
    fun setUpdateWifiOnly(enabled: Boolean)
    fun setIncludePrereleases(enabled: Boolean)
    fun downloadUpdate()
    fun cancelUpdate()
    fun installUpdate()
}
