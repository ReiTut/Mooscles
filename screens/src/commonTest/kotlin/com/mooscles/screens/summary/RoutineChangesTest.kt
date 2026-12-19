package com.mooscles.screens.summary

import com.mooscles.ui.ExerciseUi
import com.mooscles.ui.PlannedExerciseUi
import com.mooscles.ui.RoutineUi
import com.mooscles.ui.SetUi
import com.mooscles.ui.WorkoutExerciseUi
import com.mooscles.ui.WorkoutUi
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/** Spec 2026-12-19 D2/D3: only the exercise list and its order count. */
class RoutineChangesTest {
    private fun exercise(id: String) = ExerciseUi(id, id, "Chest", "Barbell")
    private fun routine(vararg ids: String) = RoutineUi("r", "Push", ids.mapIndexed { i, id -> PlannedExerciseUi("p$i", exercise(id)) })
    private fun workout(vararg ids: String, routineId: String? = "r", sets: List<SetUi> = emptyList()) =
        WorkoutUi("w", "Push", 0L, 1L, ids.mapIndexed { i, id -> WorkoutExerciseUi("e$i", exercise(id), sets) }, sourceRoutineId = routineId)

    @Test fun sameListIsNoChangeWhateverTheSets() =
        assertNull(changedRoutine(workout("a", "b", sets = listOf(SetUi("s", reps = 9, weightKg = 99.0, completed = true))), listOf(routine("a", "b"))))

    @Test fun reorderAddRemoveAndSwapAreChanges() {
        val routines = listOf(routine("a", "b"))
        listOf(workout("b", "a"), workout("a", "b", "c"), workout("a"), workout("a", "c")).forEach {
            assertEquals("r", changedRoutine(it, routines)?.id)
        }
    }

    @Test fun theSameExerciseTwiceCountsBothTimes() =
        assertEquals("r", changedRoutine(workout("a", "a"), listOf(routine("a")))?.id)

    @Test fun noRoutineOrADeletedOneIsNeverAChange() {
        assertNull(changedRoutine(workout("a", routineId = null), listOf(routine("b"))))
        assertNull(changedRoutine(workout("a", routineId = "gone"), listOf(routine("b"))))
    }
}
