package com.mooscles.ui

import androidx.compose.runtime.Composable
import com.mooscles.backup.ImportSummary
import com.mooscles.designsystem.format.MoosclesNumbers
import com.mooscles.designsystem.format.currentNumberLocale
import com.mooscles.designsystem.format.pluralCount
import com.mooscles.designsystem.resources.Res
import com.mooscles.designsystem.resources.settings_custom_exercises
import com.mooscles.designsystem.resources.settings_data_exported
import com.mooscles.designsystem.resources.settings_data_imported
import com.mooscles.designsystem.resources.settings_data_notice_damaged
import com.mooscles.designsystem.resources.settings_data_notice_export_file_failed
import com.mooscles.designsystem.resources.settings_data_notice_import_file_failed
import com.mooscles.designsystem.resources.settings_data_notice_invalid_data
import com.mooscles.designsystem.resources.settings_data_notice_newer_version
import com.mooscles.designsystem.resources.settings_data_notice_not_a_backup
import com.mooscles.designsystem.resources.settings_data_working_check
import com.mooscles.designsystem.resources.settings_data_working_export
import com.mooscles.designsystem.resources.settings_data_working_import
import com.mooscles.designsystem.resources.settings_import_add
import com.mooscles.designsystem.resources.settings_import_counts
import com.mooscles.designsystem.resources.settings_import_prefs
import com.mooscles.designsystem.resources.settings_routines
import com.mooscles.designsystem.resources.settings_updates_notes_unavailable
import com.mooscles.designsystem.resources.settings_updates_notice_allow_installs
import com.mooscles.designsystem.resources.settings_updates_notice_apk_missing
import com.mooscles.designsystem.resources.settings_updates_notice_auto_download_paused
import com.mooscles.designsystem.resources.settings_updates_notice_available
import com.mooscles.designsystem.resources.settings_updates_notice_cancelled
import com.mooscles.designsystem.resources.settings_updates_notice_check_failed
import com.mooscles.designsystem.resources.settings_updates_notice_check_just_ran
import com.mooscles.designsystem.resources.settings_updates_notice_check_queued
import com.mooscles.designsystem.resources.settings_updates_notice_checking
import com.mooscles.designsystem.resources.settings_updates_notice_checks_paused
import com.mooscles.designsystem.resources.settings_updates_notice_confirmation_closed
import com.mooscles.designsystem.resources.settings_updates_notice_deferred
import com.mooscles.designsystem.resources.settings_updates_notice_download_failed
import com.mooscles.designsystem.resources.settings_updates_notice_download_queued
import com.mooscles.designsystem.resources.settings_updates_notice_download_retrying
import com.mooscles.designsystem.resources.settings_updates_notice_downloading
import com.mooscles.designsystem.resources.settings_updates_notice_install_cancelled
import com.mooscles.designsystem.resources.settings_updates_notice_install_failed
import com.mooscles.designsystem.resources.settings_updates_notice_install_start_failed
import com.mooscles.designsystem.resources.settings_updates_notice_installed
import com.mooscles.designsystem.resources.settings_updates_notice_installing
import com.mooscles.designsystem.resources.settings_updates_notice_no_compatible_update
import com.mooscles.designsystem.resources.settings_updates_notice_permission_not_enabled
import com.mooscles.designsystem.resources.settings_updates_notice_previous_install_incomplete
import com.mooscles.designsystem.resources.settings_updates_notice_ready_allow_when_asked
import com.mooscles.designsystem.resources.settings_updates_notice_ready_finish_workout
import com.mooscles.designsystem.resources.settings_updates_notice_ready_for_approval
import com.mooscles.designsystem.resources.settings_updates_notice_ready_workout_saved
import com.mooscles.designsystem.resources.settings_updates_notice_settings_unreadable
import com.mooscles.designsystem.resources.settings_updates_notice_state_unreadable
import com.mooscles.designsystem.resources.settings_updates_notice_up_to_date
import com.mooscles.designsystem.resources.settings_updates_notice_updated_to
import com.mooscles.designsystem.resources.settings_updates_notice_updater_failed
import com.mooscles.designsystem.resources.settings_updates_notice_verified
import com.mooscles.designsystem.resources.settings_updates_notice_verifying
import com.mooscles.designsystem.resources.settings_updates_notice_waiting_for_confirmation
import com.mooscles.designsystem.resources.settings_updates_notice_waiting_for_wifi
import com.mooscles.designsystem.resources.settings_updates_problem_android_refused
import com.mooscles.designsystem.resources.settings_updates_problem_checksum_mismatch
import com.mooscles.designsystem.resources.settings_updates_problem_connection
import com.mooscles.designsystem.resources.settings_updates_problem_download_incomplete
import com.mooscles.designsystem.resources.settings_updates_problem_github_unavailable
import com.mooscles.designsystem.resources.settings_updates_problem_invalid_release_data
import com.mooscles.designsystem.resources.settings_updates_problem_needs_newer_android
import com.mooscles.designsystem.resources.settings_updates_problem_not_enough_storage
import com.mooscles.designsystem.resources.settings_updates_problem_not_newer
import com.mooscles.designsystem.resources.settings_updates_problem_rate_limited
import com.mooscles.designsystem.resources.settings_updates_problem_releases_unavailable
import com.mooscles.designsystem.resources.settings_updates_problem_signing_mismatch
import com.mooscles.designsystem.resources.settings_updates_problem_unknown
import com.mooscles.designsystem.resources.settings_updates_size_kb
import com.mooscles.designsystem.resources.settings_updates_size_mb
import com.mooscles.designsystem.resources.settings_updates_status_approval_required
import com.mooscles.designsystem.resources.settings_updates_status_available
import com.mooscles.designsystem.resources.settings_updates_status_cancelled
import com.mooscles.designsystem.resources.settings_updates_status_checking
import com.mooscles.designsystem.resources.settings_updates_status_deferred
import com.mooscles.designsystem.resources.settings_updates_status_downloading
import com.mooscles.designsystem.resources.settings_updates_status_failed
import com.mooscles.designsystem.resources.settings_updates_status_idle
import com.mooscles.designsystem.resources.settings_updates_status_installing
import com.mooscles.designsystem.resources.settings_updates_status_permission_required
import com.mooscles.designsystem.resources.settings_updates_status_ready
import com.mooscles.designsystem.resources.settings_updates_status_succeeded
import com.mooscles.designsystem.resources.settings_updates_status_verifying
import com.mooscles.designsystem.resources.settings_updates_status_waiting_for_wifi
import com.mooscles.designsystem.resources.settings_workouts
import com.mooscles.designsystem.resources.settings_workouts_kept
import com.mooscles.screens.workout.uiErrorText
import java.text.DateFormat
import java.util.Date
import org.jetbrains.compose.resources.stringResource

/** "2 workouts, 1 routine and 1 custom exercise"; zero stays plural in every language. */
@Composable
private fun backupCountsText(workouts: Int, routines: Int, customExercises: Int): String = stringResource(
    Res.string.settings_import_counts,
    pluralCount(Res.plurals.settings_workouts, workouts),
    pluralCount(Res.plurals.settings_routines, routines),
    pluralCount(Res.plurals.settings_custom_exercises, customExercises),
)

/** Body of the import confirmation dialog. */
@Composable
fun importSummaryText(summary: ImportSummary): String {
    val counts = backupCountsText(summary.workoutsAdded, summary.routinesAdded, summary.customExercisesAdded)
    return buildString {
        append(stringResource(Res.string.settings_import_add, counts))
        if (summary.workoutsKept > 0) {
            append(' ').append(pluralCount(Res.plurals.settings_workouts_kept, summary.workoutsKept))
        }
        if (summary.restoresPreferences) append(' ').append(stringResource(Res.string.settings_import_prefs))
    }
}

/** What the backup is doing, over its progress bar. */
@Composable
fun backupWorkText(work: BackupWork): String = stringResource(
    when (work) {
        BackupWork.EXPORT -> Res.string.settings_data_working_export
        BackupWork.CHECK -> Res.string.settings_data_working_check
        BackupWork.IMPORT -> Res.string.settings_data_working_import
    },
)

/** How the last export or import ended. */
@Composable
fun backupNoticeText(notice: BackupNotice): String = when (notice) {
    is BackupNotice.Exported ->
        stringResource(Res.string.settings_data_exported, backupCountsText(notice.workouts, notice.routines, notice.customExercises))
    is BackupNotice.Imported ->
        stringResource(Res.string.settings_data_imported, backupCountsText(notice.workouts, notice.routines, notice.customExercises))
    BackupNotice.ExportFileFailed -> stringResource(Res.string.settings_data_notice_export_file_failed)
    BackupNotice.ImportFileFailed -> stringResource(Res.string.settings_data_notice_import_file_failed)
    BackupNotice.NotABackup -> stringResource(Res.string.settings_data_notice_not_a_backup)
    BackupNotice.NewerVersion -> stringResource(Res.string.settings_data_notice_newer_version)
    BackupNotice.Damaged -> stringResource(Res.string.settings_data_notice_damaged)
    BackupNotice.InvalidData -> stringResource(Res.string.settings_data_notice_invalid_data)
    is BackupNotice.Failed -> uiErrorText(notice.error)
}

/** Title of the update status block; the English titles are the ones the app shipped before. */
@Composable
fun updateStatusTitleText(phase: UpdatePhase): String = stringResource(
    when (phase) {
        UpdatePhase.IDLE -> Res.string.settings_updates_status_idle
        UpdatePhase.CHECKING -> Res.string.settings_updates_status_checking
        UpdatePhase.AVAILABLE -> Res.string.settings_updates_status_available
        UpdatePhase.WAITING_FOR_WIFI -> Res.string.settings_updates_status_waiting_for_wifi
        UpdatePhase.DOWNLOADING -> Res.string.settings_updates_status_downloading
        UpdatePhase.VERIFYING -> Res.string.settings_updates_status_verifying
        UpdatePhase.READY -> Res.string.settings_updates_status_ready
        UpdatePhase.DEFERRED -> Res.string.settings_updates_status_deferred
        UpdatePhase.PERMISSION_REQUIRED -> Res.string.settings_updates_status_permission_required
        UpdatePhase.APPROVAL_REQUIRED -> Res.string.settings_updates_status_approval_required
        UpdatePhase.INSTALLING -> Res.string.settings_updates_status_installing
        UpdatePhase.SUCCEEDED -> Res.string.settings_updates_status_succeeded
        UpdatePhase.FAILED -> Res.string.settings_updates_status_failed
        UpdatePhase.CANCELLED -> Res.string.settings_updates_status_cancelled
    },
)

/**
 * Download size: one decimal in MB from 1 MiB up (separator by language), whole KB below.
 * The rounding is half up, as `%.1f` did.
 */
@Composable
fun updateSizeText(bytes: Long): String {
    if (bytes >= BYTES_PER_MB) {
        val tenths = (bytes * 10.0 / BYTES_PER_MB + 0.5).toLong()
        val plain = "${tenths / 10}.${tenths % 10}"
        return stringResource(Res.string.settings_updates_size_mb, MoosclesNumbers.localize(plain, currentNumberLocale()))
    }
    return stringResource(Res.string.settings_updates_size_kb, (bytes.coerceAtLeast(0) / 1024).toString())
}

private const val BYTES_PER_MB = 1_048_576L

/** What the updater last did or needs, under the status title. */
@Composable
fun updateNoticeText(notice: UpdateNotice): String = when (notice) {
    UpdateNotice.PermissionNotEnabled -> stringResource(Res.string.settings_updates_notice_permission_not_enabled)
    UpdateNotice.ReadyForApproval -> stringResource(Res.string.settings_updates_notice_ready_for_approval)
    UpdateNotice.ReadyWorkoutSaved -> stringResource(Res.string.settings_updates_notice_ready_workout_saved)
    is UpdateNotice.ChecksPaused -> stringResource(Res.string.settings_updates_notice_checks_paused, DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(notice.untilMillis)))
    UpdateNotice.CheckJustRan -> stringResource(Res.string.settings_updates_notice_check_just_ran)
    UpdateNotice.CheckQueued -> stringResource(Res.string.settings_updates_notice_check_queued)
    UpdateNotice.Checking -> stringResource(Res.string.settings_updates_notice_checking)
    is UpdateNotice.Available -> stringResource(Res.string.settings_updates_notice_available, notice.versionName)
    UpdateNotice.NoCompatibleUpdate -> stringResource(Res.string.settings_updates_notice_no_compatible_update)
    UpdateNotice.UpToDate -> stringResource(Res.string.settings_updates_notice_up_to_date)
    UpdateNotice.WaitingForWifi -> stringResource(Res.string.settings_updates_notice_waiting_for_wifi)
    UpdateNotice.DownloadQueued -> stringResource(Res.string.settings_updates_notice_download_queued)
    UpdateNotice.Downloading -> stringResource(Res.string.settings_updates_notice_downloading)
    UpdateNotice.Verifying -> stringResource(Res.string.settings_updates_notice_verifying)
    UpdateNotice.Verified -> stringResource(Res.string.settings_updates_notice_verified)
    UpdateNotice.DownloadRetrying -> stringResource(Res.string.settings_updates_notice_download_retrying)
    UpdateNotice.Cancelled -> stringResource(Res.string.settings_updates_notice_cancelled)
    UpdateNotice.AutoDownloadPaused -> stringResource(Res.string.settings_updates_notice_auto_download_paused)
    UpdateNotice.AllowInstalls -> stringResource(Res.string.settings_updates_notice_allow_installs)
    UpdateNotice.WaitingForConfirmation -> stringResource(Res.string.settings_updates_notice_waiting_for_confirmation)
    UpdateNotice.ConfirmationClosed -> stringResource(Res.string.settings_updates_notice_confirmation_closed)
    UpdateNotice.Deferred -> stringResource(Res.string.settings_updates_notice_deferred)
    UpdateNotice.ApkMissing -> stringResource(Res.string.settings_updates_notice_apk_missing)
    UpdateNotice.ReadyAllowWhenAsked -> stringResource(Res.string.settings_updates_notice_ready_allow_when_asked)
    UpdateNotice.Installing -> stringResource(Res.string.settings_updates_notice_installing)
    UpdateNotice.ReadyFinishWorkout -> stringResource(Res.string.settings_updates_notice_ready_finish_workout)
    UpdateNotice.Installed -> stringResource(Res.string.settings_updates_notice_installed)
    UpdateNotice.InstallCancelled -> stringResource(Res.string.settings_updates_notice_install_cancelled)
    is UpdateNotice.UpdatedTo -> stringResource(Res.string.settings_updates_notice_updated_to, notice.versionName)
    UpdateNotice.PreviousInstallIncomplete -> stringResource(Res.string.settings_updates_notice_previous_install_incomplete)
    UpdateNotice.SettingsUnreadable -> stringResource(Res.string.settings_updates_notice_settings_unreadable)
    UpdateNotice.StateUnreadable -> stringResource(Res.string.settings_updates_notice_state_unreadable)
    is UpdateNotice.CheckFailed -> stringResource(Res.string.settings_updates_notice_check_failed, updateProblemText(notice.problem))
    is UpdateNotice.DownloadFailed -> stringResource(Res.string.settings_updates_notice_download_failed, updateProblemText(notice.problem))
    is UpdateNotice.InstallStartFailed -> stringResource(Res.string.settings_updates_notice_install_start_failed, updateProblemText(notice.problem))
    is UpdateNotice.InstallFailed -> stringResource(Res.string.settings_updates_notice_install_failed, updateProblemText(notice.problem))
    is UpdateNotice.UpdaterFailed -> stringResource(Res.string.settings_updates_notice_updater_failed, updateProblemText(notice.problem))
}

/** Why it could not go on and what to do about it, as a sentence inside a failure notice. */
@Composable
fun updateProblemText(problem: UpdateProblem): String = stringResource(
    when (problem) {
        UpdateProblem.CONNECTION -> Res.string.settings_updates_problem_connection
        UpdateProblem.RATE_LIMITED -> Res.string.settings_updates_problem_rate_limited
        UpdateProblem.GITHUB_UNAVAILABLE -> Res.string.settings_updates_problem_github_unavailable
        UpdateProblem.RELEASES_UNAVAILABLE -> Res.string.settings_updates_problem_releases_unavailable
        UpdateProblem.INVALID_RELEASE_DATA -> Res.string.settings_updates_problem_invalid_release_data
        UpdateProblem.DOWNLOAD_INCOMPLETE -> Res.string.settings_updates_problem_download_incomplete
        UpdateProblem.CHECKSUM_MISMATCH -> Res.string.settings_updates_problem_checksum_mismatch
        UpdateProblem.SIGNING_MISMATCH -> Res.string.settings_updates_problem_signing_mismatch
        UpdateProblem.NOT_NEWER -> Res.string.settings_updates_problem_not_newer
        UpdateProblem.NEEDS_NEWER_ANDROID -> Res.string.settings_updates_problem_needs_newer_android
        UpdateProblem.NOT_ENOUGH_STORAGE -> Res.string.settings_updates_problem_not_enough_storage
        UpdateProblem.ANDROID_REFUSED -> Res.string.settings_updates_problem_android_refused
        UpdateProblem.UNKNOWN -> Res.string.settings_updates_problem_unknown
    },
)
