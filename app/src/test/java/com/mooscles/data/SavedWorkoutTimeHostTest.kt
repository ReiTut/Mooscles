package com.mooscles.data

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import com.mooscles.backup.BackupApp
import com.mooscles.backup.BackupCodec
import com.mooscles.backup.BackupPreferences
import com.mooscles.domain.WorkoutCalculations
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SavedWorkoutTimeHostTest {
    private lateinit var db: WorkoutDatabase
    private lateinit var repo: WorkoutRepository
    private val now = 100_000L

    @Before fun setup() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, WorkoutDatabase::class.java).setDriver(AndroidSQLiteDriver()).build()
        repo = WorkoutRepository(db)
        repo.initialize()
        db.dao().insertWorkout(Workout(id = "saved", name = "Workout", startedAt = 10_000L,
            endedAt = 30_000L, status = WorkoutStatus.FINISHED))
    }

    @After fun close() = db.close()

    @Test fun changesOnlyRequestedTimeAndPreservesConcurrentRename() = runBlocking {
        repo.renameWorkout("saved", "Renamed")
        repo.updateSavedWorkoutStart("saved", 20_000L, now)
        repo.updateSavedWorkoutEnd("saved", 40_000L, now)
        assertEquals(Workout(id = "saved", name = "Renamed", startedAt = 20_000L,
            endedAt = 40_000L, status = WorkoutStatus.FINISHED), repo.workout("saved"))
    }

    @Test fun rejectsInvalidAndFutureValuesWithoutWriting() = runBlocking {
        val original = repo.workout("saved")
        for (change in listOf<suspend () -> Unit>(
            { repo.updateSavedWorkoutStart("saved", 0L, now) },
            { repo.updateSavedWorkoutStart("saved", 31_000L, now) },
            { repo.updateSavedWorkoutEnd("saved", 9_000L, now) },
            { repo.updateSavedWorkoutEnd("saved", now + 1L, now) },
        )) {
            try { change(); fail("Expected validation failure") } catch (_: DataRuleException) {}
            assertEquals(original, repo.workout("saved"))
        }
        repo.updateSavedWorkoutEnd("saved", 10_000L, now)
        assertEquals(10_000L, repo.workout("saved")?.endedAt)
    }

    @Test fun refusesMissingAndActiveWorkouts() = runBlocking {
        db.dao().insertWorkout(Workout(id = "active", name = "Active", startedAt = 10_000L))
        val before = repo.snapshot()
        for (id in listOf("active", "missing")) {
            try { repo.updateSavedWorkoutEnd(id, 20_000L, now); fail("Expected refusal") }
            catch (_: DataRuleException) {}
        }
        assertEquals(before, repo.snapshot())
    }

    @Test fun nullEndIsPreservedUntilExplicitlySet() = runBlocking {
        db.dao().insertWorkout(Workout(id = "legacy", name = "Legacy", startedAt = 10_000L, status = WorkoutStatus.FINISHED))
        repo.updateSavedWorkoutStart("legacy", 20_000L, now)
        assertNull(repo.workout("legacy")?.endedAt)
        repo.updateSavedWorkoutEnd("legacy", 30_000L, now)
        assertEquals(30_000L, repo.workout("legacy")?.endedAt)
    }

    @Test fun movingStartRecalculatesRecordsWithoutChangingSetsOrOtherWorkouts() = runBlocking {
        val dao = db.dao()
        val exercise = Exercise("press", "Press", MuscleGroup.CHEST, Equipment.BARBELL, LoadConvention.TOTAL_LOAD, custom = true)
        dao.insertExercise(exercise)
        dao.insertWorkout(Workout(id = "other", name = "Other", startedAt = 40_000L, endedAt = 50_000L, status = WorkoutStatus.FINISHED))
        val first = WorkoutExercise("first", "saved", exercise.id, exercise.name, exercise.muscle, exercise.equipment, exercise.convention)
        val second = WorkoutExercise("second", "other", exercise.id, exercise.name, exercise.muscle, exercise.equipment, exercise.convention)
        dao.insertWorkoutExercises(listOf(first, second))
        dao.insertSets(listOf(WorkoutSet("s1", first.id, reps = 5, weightKg = 50.0, completed = true),
            WorkoutSet("s2", second.id, reps = 5, weightKg = 60.0, completed = true)))
        val before = repo.snapshot()
        assertEquals(50.0, WorkoutCalculations.historyRecords(before).weight.getValue("other").single().previousWeightKg!!, 0.0)
        repo.updateSavedWorkoutEnd("saved", 70_000L, now)
        repo.updateSavedWorkoutStart("saved", 60_000L, now)
        val after = repo.snapshot()
        assertTrue(WorkoutCalculations.historyRecords(after).weight.getValue("saved").isEmpty())
        assertNull(WorkoutCalculations.historyRecords(after).weight.getValue("other").single().previousWeightKg)
        assertEquals(before.sets, after.sets)
        assertEquals(before.workoutExercises, after.workoutExercises)
        assertEquals(before.workouts.single { it.id == "other" }, after.workouts.single { it.id == "other" })
    }

    @Test fun backupRoundTripKeepsChangedTimesAndMissingEnd() = runBlocking {
        db.dao().insertWorkout(Workout(id = "legacy", name = "Legacy", startedAt = 10_000L, status = WorkoutStatus.FINISHED))
        repo.updateSavedWorkoutEnd("saved", 25_000L, now)
        val backup = repo.exportBackup(BackupPreferences(false, "system", true, 120, RoutineFolder.DEFAULT_ID),
            BackupApp("test", 1, "android"), "2026-01-01T00:00:00Z")
        val decoded = BackupCodec.decode(BackupCodec.encode(backup))
        val context = ApplicationProvider.getApplicationContext<Context>()
        val otherDb = Room.inMemoryDatabaseBuilder(context, WorkoutDatabase::class.java).setDriver(AndroidSQLiteDriver()).build()
        try {
            val other = WorkoutRepository(otherDb)
            other.initialize()
            other.importBackup(decoded)
            assertEquals(repo.workout("saved"), other.workout("saved"))
            assertNull(other.workout("legacy")?.endedAt)
        } finally {
            otherDb.close()
        }
    }
}
