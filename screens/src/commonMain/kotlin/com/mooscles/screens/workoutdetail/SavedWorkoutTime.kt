package com.mooscles.screens.workoutdetail

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

internal object SavedWorkoutTime {
    fun format(value: Long, zone: TimeZone): String {
        val time = Instant.fromEpochMilliseconds(value).toLocalDateTime(zone)
        return "${time.hour.toString().padStart(2, '0')}:${time.minute.toString().padStart(2, '0')}"
    }

    fun parse(text: String, dateOf: Long, zone: TimeZone): Long? = at(text, date(dateOf, zone), zone)

    /**
     * The end is the first [text] time from the start's minute on: the start's day, or the next day for an
     * overnight workout. An end saved days later (a workout finished late) comes back to the start.
     */
    fun parseEnd(text: String, start: Long, zone: TimeZone): Long? {
        val day = date(start, zone)
        val sameDay = at(text, day, zone) ?: return null
        return if (sameMinuteOrLater(sameDay, start)) sameDay else at(text, day.plus(1, DateTimeUnit.DAY), zone)
    }

    /** The editor works in whole minutes, so seconds never decide an order or a change. */
    private fun sameMinuteOrLater(value: Long, than: Long): Boolean =
        value.milliseconds.inWholeMinutes >= than.milliseconds.inWholeMinutes

    fun sameMinute(a: Long, b: Long): Boolean = a.milliseconds.inWholeMinutes == b.milliseconds.inWholeMinutes

    private fun date(value: Long, zone: TimeZone) = Instant.fromEpochMilliseconds(value).toLocalDateTime(zone).date

    private fun at(text: String, date: LocalDate, zone: TimeZone): Long? {
        if (text.length != 5 || text[2] != ':' || text.indices.any { it != 2 && text[it] !in '0'..'9' }) return null
        val hour = text.substring(0, 2).toInt()
        val minute = text.substring(3, 5).toInt()
        if (hour !in 0..23 || minute !in 0..59) return null
        val instant = LocalDateTime(date.year, date.month, date.day, hour, minute).toInstant(zone)
        val result = instant.toLocalDateTime(zone)
        if (result.date != date || result.hour != hour || result.minute != minute) return null
        return instant.toEpochMilliseconds()
    }
}
