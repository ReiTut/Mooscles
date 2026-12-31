package com.mooscles.screens.workout

import com.mooscles.ui.RoutineUi
import com.mooscles.ui.WorkoutUi

/**
 * Spec 2026-12-19 D2/D3: the routine [workout] was started from, when the workout's exercises or their order differ
 * from the routine's; null when they match, the workout had no routine or that routine is gone. Every exercise the
 * workout still lists counts, done or not; sets and loads never do.
 */
internal fun changedRoutine(workout: WorkoutUi, routines: List<RoutineUi>): RoutineUi? {
    val routine = routines.firstOrNull { it.id == workout.sourceRoutineId } ?: return null
    return routine.takeIf { plan -> plan.exercises.map { it.exercise.id } != workout.exercises.map { it.exercise.id } }
}
