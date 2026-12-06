package com.mooscles.screens.workoutdetail

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

internal object SavedWorkoutTime {
    fun format(value: Long, zone: TimeZone): String {
        val time = Instant.fromEpochMilliseconds(value).toLocalDateTime(zone)
        return "${time.hour.toString().padStart(2, '0')}:${time.minute.toString().padStart(2, '0')}"
    }

    fun parse(text: String, dateOf: Long, zone: TimeZone): Long? {
        if (text.length != 5 || text[2] != ':' || text.indices.any { it != 2 && text[it] !in '0'..'9' }) return null
        val hour = text.substring(0, 2).toInt()
        val minute = text.substring(3, 5).toInt()
        if (hour !in 0..23 || minute !in 0..59) return null
        val date = Instant.fromEpochMilliseconds(dateOf).toLocalDateTime(zone).date
        val instant = LocalDateTime(date.year, date.month, date.day, hour, minute).toInstant(zone)
        val result = instant.toLocalDateTime(zone)
        if (result.date != date || result.hour != hour || result.minute != minute) return null
        return instant.toEpochMilliseconds()
    }
}
