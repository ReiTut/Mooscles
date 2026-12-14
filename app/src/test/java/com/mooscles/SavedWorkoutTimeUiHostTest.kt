package com.mooscles

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.mooscles.designsystem.theme.MoosclesDesignTheme
import com.mooscles.screens.workoutdetail.WorkoutDetailRoute
import com.mooscles.ui.MoosclesActions
import com.mooscles.ui.UiState
import com.mooscles.ui.WorkoutUi
import java.lang.reflect.Proxy
import java.time.LocalDateTime
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@LooperMode(LooperMode.Mode.PAUSED)
class SavedWorkoutTimeUiHostTest {
    @get:Rule val compose = createComposeRule()
    private fun time(hour: Int) = LocalDateTime.of(2024, 1, 1, hour, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    private var state by mutableStateOf(UiState(loading = false, history = listOf(
        WorkoutUi("saved", "Workout", time(17), time(19)),
    )))
    private var failNext = false
    private var holdNext = false
    private var heldEnd: Long? = null
    private var writes = 0

    private val actions = Proxy.newProxyInstance(MoosclesActions::class.java.classLoader, arrayOf(MoosclesActions::class.java)) { proxy, method, args ->
        when (method.name) {
            "hashCode" -> System.identityHashCode(proxy)
            "equals" -> proxy === args?.firstOrNull()
            "toString" -> "Time test actions"
            "updateSavedWorkoutEnd" -> {
                writes++
                if (holdNext) {
                    heldEnd = args!![1] as Long
                } else if (failNext) {
                    failNext = false
                    state = state.copy(subjectFailures = mapOf("saved" to 1))
                } else {
                    state = state.copy(history = state.history.map { it.copy(endedAt = args!![1] as Long) })
                }
                null
            }
            "updateSavedWorkoutStart" -> {
                writes++
                state = state.copy(history = state.history.map { it.copy(startedAt = args!![1] as Long) })
                null
            }
            else -> null
        }
    } as MoosclesActions

    private fun openEditor(openEnd: Boolean = true, choose: Boolean = true) {
        compose.setContent {
            MaterialTheme {
                MoosclesDesignTheme(dark = false, reducedMotion = true) {
                    WorkoutDetailRoute("saved", state, actions, {}, {}, {}, {})
                }
            }
        }
        compose.onNodeWithTag("detail-edit-times").assertDoesNotExist()
        compose.onNodeWithTag("detail-menu").performClick()
        compose.onNodeWithTag("detail-menu-edit").performClick()
        compose.onAllNodesWithText("Edit workout").onLast().performClick()
        compose.onNodeWithTag("detail-edit-times").assert(hasAnyAncestor(hasTestTag("detail-statistics"))).performScrollTo().performClick()
        if (choose) compose.onNodeWithTag(if (openEnd) "detail-edit-end-time" else "detail-edit-start-time").performClick()
    }

    @Test fun menuEditCorrectsEndAndUpdatesDuration() {
        openEditor()
        compose.onNodeWithTag("detail-time-input").performTextReplacement("18:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.waitForIdle()
        assertEquals(time(18), state.history.single().endedAt)
        assertEquals(time(17), state.history.single().startedAt)
        assertEquals(1, writes)
        compose.onNodeWithTag("detail-time-input").assertDoesNotExist()
        compose.onNodeWithText("1 h").assertExists()
    }

    @Test fun invalidInputAndFailurePreserveDraftForRetry() {
        openEditor()
        compose.onNodeWithTag("detail-time-input").performTextReplacement("25:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.onNodeWithText("Enter a valid time in HH:MM.").assertExists()
        assertEquals(0, writes)
        compose.onNodeWithTag("detail-time-input").performTextReplacement("18:00")
        failNext = true
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.onNodeWithText("Could not confirm the change. It may still be saved; check the workout before trying again.").assertExists()
        compose.onNodeWithText("Close").assertExists()
        compose.onNodeWithTag("detail-time-input").assertTextContains("18:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.waitForIdle()
        assertEquals(time(18), state.history.single().endedAt)
    }

    @Test fun absentEndStaysAbsentUntilEntered() {
        state = state.copy(history = listOf(state.history.single().copy(endedAt = null)))
        openEditor(choose = false)
        compose.onNodeWithTag("detail-edit-end-time").assert(hasText("Not recorded", substring = true)).performClick()
        compose.onNodeWithTag("detail-time-cancel").performClick()
        assertEquals(null, state.history.single().endedAt)
        compose.onNodeWithTag("detail-edit-times").performScrollTo().performClick()
        compose.onNodeWithTag("detail-edit-end-time").performClick()
        compose.onNodeWithTag("detail-time-input").performTextReplacement("18:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.waitForIdle()
        assertEquals(time(18), state.history.single().endedAt)
    }

    @Test fun endSavedOnALaterDayMovesBackToTheStartDay() {
        val nextMorning = LocalDateTime.of(2024, 1, 2, 8, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
        state = state.copy(history = listOf(state.history.single().copy(endedAt = nextMorning)))
        openEditor()
        compose.onNodeWithTag("detail-time-input").performTextReplacement("19:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.waitForIdle()
        assertEquals(time(19), state.history.single().endedAt)
        assertEquals(1, writes)
    }

    @Test fun confirmingAnUnchangedMinuteDoesNotRewriteSeconds() {
        state = state.copy(history = listOf(state.history.single().copy(endedAt = time(19) + 35_123)))
        openEditor()
        compose.onNodeWithTag("detail-time-done").performClick()
        assertEquals(time(19) + 35_123, state.history.single().endedAt)
        assertEquals(0, writes)
    }

    @Test fun startTimeCanBeChangedIndependently() {
        openEditor(openEnd = false)
        compose.onNodeWithTag("detail-time-input").performTextReplacement("16:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.waitForIdle()
        assertEquals(time(16), state.history.single().startedAt)
        assertEquals(time(19), state.history.single().endedAt)
    }

    @Test fun timeChooserShowsBothValuesAndCanBeDismissedWithoutSaving() {
        openEditor(choose = false)
        compose.onNodeWithTag("detail-edit-start-time").assert(hasText("17:00", substring = true))
        compose.onNodeWithTag("detail-edit-end-time").assert(hasText("19:00", substring = true))
        compose.onNodeWithTag("sheet-scrim").performClick()
        compose.onNodeWithTag("detail-edit-start-time").assertDoesNotExist()
        assertEquals(0, writes)
    }

    @Test fun delayedWriteCannotBeCancelledWhileAwaitingTheEcho() {
        openEditor()
        holdNext = true
        compose.onNodeWithTag("detail-time-input").performTextReplacement("18:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.onNodeWithTag("detail-time-done").assertIsNotEnabled()
        compose.onNodeWithTag("detail-time-cancel").assertIsNotEnabled()
        compose.runOnIdle {
            state = state.copy(history = state.history.map { it.copy(endedAt = heldEnd) })
        }
        compose.waitForIdle()
        compose.onNodeWithTag("detail-time-input").assertDoesNotExist()
        assertEquals(time(18), state.history.single().endedAt)
    }

    @Test fun lateEchoAfterTimeoutDoesNotLoseTheDraftOrClaimCancellation() {
        openEditor()
        holdNext = true
        compose.onNodeWithTag("detail-time-input").performTextReplacement("18:00")
        compose.onNodeWithTag("detail-time-done").performClick()
        compose.mainClock.advanceTimeBy(16_000)
        compose.onNodeWithText("Could not confirm the change. It may still be saved; check the workout before trying again.").assertExists()
        compose.onNodeWithText("Close").assertExists()
        compose.onNodeWithTag("detail-time-input").assertTextContains("18:00")
        compose.runOnIdle { state = state.copy(history = state.history.map { it.copy(endedAt = heldEnd) }) }
        compose.onNodeWithTag("detail-time-done").performClick()
        assertEquals(time(18), state.history.single().endedAt)
        assertEquals(1, writes)
    }
}
