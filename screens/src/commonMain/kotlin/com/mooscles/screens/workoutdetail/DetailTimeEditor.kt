package com.mooscles.screens.workoutdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import com.mooscles.designsystem.components.MBottomSheet
import com.mooscles.designsystem.components.MButton
import com.mooscles.designsystem.components.MButtonVariant
import com.mooscles.designsystem.components.MText
import com.mooscles.designsystem.components.MTextField
import com.mooscles.designsystem.icons.MIcons
import com.mooscles.designsystem.theme.MTheme
import com.mooscles.domain.currentTimeMillis
import com.mooscles.screens.format.ScreenDates
import com.mooscles.screens.format.shortDateAged
import com.mooscles.screens.resources.*
import com.mooscles.screens.workout.MenuItem
import com.mooscles.ui.MoosclesActions
import com.mooscles.ui.UiState
import com.mooscles.ui.WorkoutUi
import kotlinx.coroutines.delay
import kotlinx.datetime.TimeZone
import org.jetbrains.compose.resources.stringResource

private data class PendingTime(val value: Long, val failures: Int)
private enum class TimeError { INVALID, RANGE, FAILED }

@Composable
internal fun DetailTimeChooser(workout: WorkoutUi, onDismiss: () -> Unit, onEdit: (Boolean) -> Unit) {
    val zone = remember { TimeZone.currentSystemDefault() }
    val today = ScreenDates.localDate(currentTimeMillis(), zone)
    val end = workout.endedAt
    val endLabel = if (end == null) stringResource(Res.string.detail_time_missing)
        else stringResource(Res.string.detail_time_value, shortDateAged(end, zone, today), SavedWorkoutTime.format(end, zone))
    MBottomSheet(onDismiss = onDismiss) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(vertical = MTheme.space.s2)) {
            MText(stringResource(Res.string.detail_edit_times), MTheme.type.titleMd,
                Modifier.fillMaxWidth().padding(horizontal = MTheme.space.s4))
            MenuItem(MIcons.Pencil, stringResource(Res.string.detail_time_row, stringResource(Res.string.detail_start_time),
                stringResource(Res.string.detail_time_value, shortDateAged(workout.startedAt, zone, today),
                    SavedWorkoutTime.format(workout.startedAt, zone))), "detail-edit-start-time") { onEdit(true) }
            MenuItem(MIcons.Pencil, stringResource(Res.string.detail_time_row, stringResource(Res.string.detail_end_time), endLabel),
                "detail-edit-end-time") { onEdit(false) }
        }
    }
}

@Composable
internal fun DetailTimeEditor(
    workout: WorkoutUi,
    ui: UiState,
    actions: MoosclesActions,
    start: Boolean,
    onDismiss: () -> Unit,
) {
    val zone = remember { TimeZone.currentSystemDefault() }
    val initial = if (start) workout.startedAt else workout.endedAt
    var value by rememberSaveable(workout.id, start, stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(initial?.let { SavedWorkoutTime.format(it, zone) } ?: ""))
    }
    var error by remember(workout.id, start) { mutableStateOf<TimeError?>(null) }
    var pending by remember(workout.id, start) { mutableStateOf<PendingTime?>(null) }
    var submitted by rememberSaveable(workout.id, start) { mutableStateOf(false) }
    val wait = MTheme.timing.saveEchoWait
    LaunchedEffect(pending, workout, ui.subjectFailures) {
        val sent = pending ?: return@LaunchedEffect
        val actual = if (start) workout.startedAt else workout.endedAt
        if (actual == sent.value) {
            pending = null
            onDismiss()
        } else if ((ui.subjectFailures[workout.id] ?: 0) > sent.failures) {
            pending = null
            error = TimeError.FAILED
        }
    }
    LaunchedEffect(pending) {
        val sent = pending ?: return@LaunchedEffect
        delay(wait)
        if (pending == sent) {
            pending = null
            error = TimeError.FAILED
        }
    }
    val parse = { text: String ->
        if (start) SavedWorkoutTime.parse(text, workout.startedAt, zone) else SavedWorkoutTime.parseEnd(text, workout.startedAt, zone)
    }
    val finish: () -> Unit = finish@{
        if (pending != null) return@finish
        val current = if (start) workout.startedAt else workout.endedAt
        val parsed = parse(value.text)
        if (parsed == null) {
            error = TimeError.INVALID
            return@finish
        }
        if (current != null && SavedWorkoutTime.sameMinute(parsed, current)) {
            onDismiss()
            return@finish
        }
        val newStart = if (start) parsed else workout.startedAt
        val newEnd = if (start) workout.endedAt else parsed
        if (newStart <= 0 || newStart > currentTimeMillis() || (newEnd != null && (newEnd < newStart || newEnd > currentTimeMillis()))) {
            error = TimeError.RANGE
            return@finish
        }
        error = null
        submitted = true
        pending = PendingTime(parsed, ui.subjectFailures[workout.id] ?: 0)
        if (start) actions.updateSavedWorkoutStart(workout.id, parsed) else actions.updateSavedWorkoutEnd(workout.id, parsed)
    }
    val label = stringResource(if (start) Res.string.detail_start_time else Res.string.detail_end_time)
    // The date follows the draft, so an end that moves back to the start's day says so before it is saved.
    val date = parse(value.text) ?: initial ?: workout.startedAt
    val today = ScreenDates.localDate(currentTimeMillis(), zone)
    val errorText = when (error) {
        TimeError.INVALID -> stringResource(Res.string.detail_time_invalid)
        TimeError.RANGE -> stringResource(Res.string.detail_time_range)
        TimeError.FAILED -> stringResource(Res.string.detail_time_failed)
        null -> null
    }
    MBottomSheet(onDismiss = { if (pending == null) onDismiss() }) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(MTheme.space.s4),
            verticalArrangement = Arrangement.spacedBy(MTheme.space.s3)) {
            MText(label, MTheme.type.titleMd)
            MText(shortDateAged(date, zone, today), MTheme.type.bodyMd)
            MTextField(value, { value = it; error = null }, label, Modifier.fillMaxWidth().testTag("detail-time-input"),
                help = stringResource(Res.string.detail_time_help), error = errorText, enabled = pending == null,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { finish() }), singleLine = true)
            MButton(stringResource(Res.string.detail_done), finish, Modifier.fillMaxWidth().testTag("detail-time-done"),
                enabled = pending == null, loading = pending != null)
            MButton(stringResource(if (submitted) Res.string.detail_time_close else Res.string.detail_cancel), { onDismiss() },
                Modifier.fillMaxWidth().testTag("detail-time-cancel"), MButtonVariant.Text, enabled = pending == null)
        }
    }
}
