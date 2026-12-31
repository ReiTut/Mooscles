package com.mooscles.data

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Spec 2026-12-19 (save workout changes to routine): D8 at every finish and D4, the exercises saved on request. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class WorkoutRoutineSyncTest {
    private val context: Context get() = ApplicationProvider.getApplicationContext()
    private lateinit var database: WorkoutDatabase
    private lateinit var repo: WorkoutRepository
    private var clock = 1000L

    @Before fun setup() = runBlocking {
        database = Room.inMemoryDatabaseBuilder(context, WorkoutDatabase::class.java).setDriver(AndroidSQLiteDriver()).build()
        repo = WorkoutRepository(database)
        repo.initialize()
    }

    @After fun close() { database.close() }

    private suspend fun movement(): String =
        repo.createCustomExercise("Test ${newId()}", MuscleGroup.CHEST, Equipment.BARBELL, LoadConvention.TOTAL_LOAD)

    /** A routine holding [exercises], each with [sets] planned sets. */
    private suspend fun routine(vararg exercises: String, sets: Int = 2): String {
        val routine = repo.createRoutine("Routine ${newId()}")
        exercises.forEach { exercise ->
            val id = repo.addRoutineExercise(routine, exercise)
            repo.updateRoutineExercise(repo.snapshot().routineExercises.single { it.id == id }.copy(plannedSets = sets))
        }
        return routine
    }

    private suspend fun start(routine: String) = repo.startRoutine(routine, now = clock.also { clock += 1000 })
    private suspend fun finish(workout: String, saveExercises: Boolean = false) =
        assertTrue(repo.finishWorkout(workout, now = clock.also { clock += 1000 }, saveExercises = saveExercises))
    private suspend fun entries(workout: String) = repo.snapshot().workoutItems(workout)
    private suspend fun sets(entryId: String) = repo.snapshot().exerciseSets(entryId)
    private suspend fun plans(routine: String) = repo.snapshot().routineItems(routine)
    private suspend fun rows(planId: String) = repo.snapshot().routineSets.filter { it.routineExerciseId == planId }.sortedBy { it.position }
    private suspend fun complete(set: WorkoutSet, weight: Double, reps: Int, warmup: Boolean = set.warmup) =
        repo.updateSet(set.copy(weightKg = weight, reps = reps, completed = true, warmup = warmup))

    @Test fun completedSetsBecomeTargetsAndSetsNotCompletedStay() = runBlocking {
        val routine = routine(movement(), sets = 3)
        val before = rows(plans(routine).single().id)
        val workout = start(routine)
        val done = sets(entries(workout).single().id)
        complete(done[0], 60.0, 10)
        complete(done[1], 62.5, 8)
        finish(workout)

        val after = rows(plans(routine).single().id)
        assertEquals(before.map { it.id }, after.map { it.id })
        assertEquals(listOf(10 to 60.0, 8 to 62.5), after.take(2).map { it.targetReps to it.targetWeightKg })
        assertTrue(after.take(2).none { it.inheritPr })
        assertEquals(before[2], after[2])
        assertEquals(10, plans(routine).single().targetReps)
    }

    @Test fun whatWasDoneWinsOverTheRecordAndStaysAfterLaterFinishes() = runBlocking {
        val routine = routine(movement(), sets = 1)
        val first = start(routine)
        complete(sets(entries(first).single().id).single(), 100.0, 5)
        finish(first)
        val second = start(routine)
        complete(sets(entries(second).single().id).single(), 80.0, 8)
        finish(second)
        // A later finish that does not complete the planned set leaves it at what was last done, not at the 100 kg record.
        val third = start(routine)
        val entry = entries(third).single().id
        val extra = repo.addSet(entry)
        complete(sets(entry).single { it.id == extra }, 70.0, 3)
        finish(third)

        val row = rows(plans(routine).single().id).first()
        assertEquals(8 to 80.0, row.targetReps to row.targetWeightKg)
        assertFalse(row.inheritPr)
    }

    @Test fun completedExtraSetIsAppendedAndTheWarmUpFlagFollowsTheSet() = runBlocking {
        val routine = routine(movement(), sets = 2)
        val workout = start(routine)
        val entry = entries(workout).single().id
        repo.addSet(entry)
        val done = sets(entry)
        complete(done[0], 20.0, 12, warmup = true)
        complete(done[2], 50.0, 6)
        finish(workout)

        val after = rows(plans(routine).single().id)
        assertEquals(3, after.size)
        assertTrue(after[0].warmup)
        assertEquals(12 to 20.0, after[0].targetReps to after[0].targetWeightKg)
        assertEquals(listOf(0, 1, 2), after.map { it.position })
        assertEquals(6 to 50.0, after[2].targetReps to after[2].targetWeightKg)
        assertFalse(after[2].inheritPr)
        assertEquals(3, plans(routine).single().plannedSets)
    }

    @Test fun swappedExerciseDeletedRoutineAndUntrainedExerciseAreLeftAlone() = runBlocking {
        val kept = movement()
        val routine = routine(kept, movement())
        val before = repo.snapshot().routineSets
        val workout = start(routine)
        val second = entries(workout)[1]
        repo.replaceWorkoutExercise(second.id, movement())
        sets(second.id).forEach { complete(it, 40.0, 10) }
        finish(workout)
        assertEquals(before, repo.snapshot().routineSets)

        val deleted = routine(kept)
        val orphan = start(deleted)
        complete(sets(entries(orphan).single().id).first(), 30.0, 5)
        repo.deleteRoutine(deleted)
        finish(orphan)
        assertEquals(WorkoutStatus.FINISHED, repo.snapshot().workouts.single { it.id == orphan }.status)
    }

    @Test fun aSetInAnotherLoadConventionOrAssistanceKindNeverBecomesATarget() = runBlocking {
        val exercise = movement()
        val routine = routine(exercise)
        val before = repo.snapshot().routineSets
        val changed = start(routine)
        repo.saveExercise(repo.exercise(exercise)!!.copy(convention = LoadConvention.PER_HAND))
        complete(sets(entries(changed).single().id).first(), 90.0, 2)
        finish(changed)
        assertEquals(before, repo.snapshot().routineSets)

        val regular = start(routine)
        val (assisted, normal) = sets(entries(regular).single().id)
        repo.updateSet(assisted.copy(weightKg = 30.0, reps = 8, completed = true, assistance = true))
        complete(normal, 15.0, 7)
        finish(regular)
        val after = rows(plans(routine).single().id)
        assertEquals(before.single { it.id == after[0].id }, after[0])
        assertEquals(7 to 15.0, after[1].targetReps to after[1].targetWeightKg)
    }

    @Test fun savingGivesTheRoutineTheWorkoutsExercisesAndOrder() = runBlocking {
        val (a, b, c, d) = List(4) { movement() }
        val routine = routine(a, b, c)
        val planA = plans(routine).first { it.exerciseId == a }
        val rowsA = rows(planA.id)
        val workout = start(routine)
        val (entryA, entryB, entryC) = entries(workout)
        repo.removeWorkoutExercise(entryB.id)
        repo.addWorkoutExercise(workout, d)
        val entryD = entries(workout).last()
        repo.reorderWorkoutExercises(workout, listOf(entryC.id, entryD.id, entryA.id))
        complete(sets(entryC.id).first(), 10.0, 10)
        val history = repo.snapshot().let { data -> data.workoutItems(workout) to data.sets.filter { s -> data.workoutItems(workout).any { it.id == s.workoutExerciseId } } }

        finish(workout, saveExercises = true)

        val after = plans(routine)
        assertEquals(listOf(c, d, a), after.map { it.exerciseId })
        assertEquals(listOf(0, 1, 2), after.map { it.position })
        assertEquals(planA.id, after.last().id)
        assertEquals(rowsA, rows(planA.id))
        assertEquals(2, rows(after[1].id).size)
        assertTrue(repo.snapshot().routineExercises.none { it.routineId == routine && it.exerciseId == b })
        assertEquals(history, repo.snapshot().let { data -> data.workoutItems(workout) to data.sets.filter { s -> data.workoutItems(workout).any { it.id == s.workoutExerciseId } } })
    }

    @Test fun notSavingKeepsTheRoutinesExercisesButStillWritesWhatWasDone() = runBlocking {
        val (a, b, c) = List(3) { movement() }
        val routine = routine(a, b)
        val workout = start(routine)
        val (entryA, entryB) = entries(workout)
        repo.addWorkoutExercise(workout, c)
        val entryC = entries(workout).last()
        repo.reorderWorkoutExercises(workout, listOf(entryC.id, entryB.id, entryA.id))
        complete(sets(entryA.id).first(), 55.0, 9)
        finish(workout)

        val after = plans(routine)
        assertEquals(listOf(a, b), after.map { it.exerciseId })
        assertEquals(9 to 55.0, rows(after.first().id).first().let { it.targetReps to it.targetWeightKg })
    }

    @Test fun savingWithADeletedRoutineOrNoneStillFinishes() = runBlocking {
        val routine = routine(movement())
        val orphan = start(routine)
        complete(sets(entries(orphan).single().id).first(), 20.0, 5)
        repo.deleteRoutine(routine)
        finish(orphan, saveExercises = true)

        val empty = repo.startEmpty()
        repo.addWorkoutExercise(empty, movement())
        complete(sets(entries(empty).single().id).first(), 20.0, 5)
        assertTrue(repo.finishWorkout(empty, saveExercises = true))
        assertTrue(repo.snapshot().workouts.all { it.status == WorkoutStatus.FINISHED })
        assertTrue(repo.snapshot().routines.none { it.id == routine })
    }
}
