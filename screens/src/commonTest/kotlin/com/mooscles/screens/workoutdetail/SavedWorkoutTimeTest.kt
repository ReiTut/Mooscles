package com.mooscles.screens.workoutdetail

import kotlinx.datetime.TimeZone
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SavedWorkoutTimeTest {
    private val zone = TimeZone.UTC

    @Test fun changesOnlyTimeAndKeepsTheOriginalLocalDate() {
        val original = 1_704_135_600_000L // 2024-01-01 19:00 UTC
        assertEquals("19:00", SavedWorkoutTime.format(original, zone))
        assertEquals(1_704_132_000_000L, SavedWorkoutTime.parse("18:00", original, zone))
    }

    @Test fun rejectsIncompleteAndOutOfRangeInput() {
        val date = 1_704_132_000_000L
        for (text in listOf("", "24:00", "12:60", "1:23", "12:3", "12:345", "aa:bb")) {
            assertNull(SavedWorkoutTime.parse(text, date, zone), text)
        }
    }

    @Test fun keepsTheEndDateOfAnOvernightWorkout() {
        val end = 1_704_157_200_000L // 2024-01-02 01:00 UTC
        assertEquals("01:00", SavedWorkoutTime.format(end, zone))
        assertEquals(1_704_153_600_000L, SavedWorkoutTime.parse("00:00", end, zone))
    }

    @Test fun endFollowsTheStartDayOrTheNextDay() {
        val start = 1_704_128_400_000L // 2024-01-01 17:00 UTC
        assertEquals(1_704_135_600_000L, SavedWorkoutTime.parseEnd("19:00", start, zone)) // same day
        assertEquals(1_704_157_200_000L, SavedWorkoutTime.parseEnd("01:00", start, zone)) // overnight
        assertEquals(start, SavedWorkoutTime.parseEnd("17:00", start + 35_000, zone)) // start's own minute stays on its day
        assertNull(SavedWorkoutTime.parseEnd("7:00", start, zone))
    }

    @Test fun neverSilentlyChangesTheEnteredLocalTime() {
        val zone = TimeZone.of("America/Sao_Paulo")
        val date = 1_541_332_800_000L
        assertNull(SavedWorkoutTime.parse("00:30", date, zone))
    }
}
