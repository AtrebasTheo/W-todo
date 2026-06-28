/*
 * Copyright (C) 2026  Shubham Gorai
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.shub39.grit.core.habits

import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.daysUntil
import kotlinx.serialization.Serializable

@Serializable
enum class ScheduleMode {
    WEEKDAYS,
    INTERVAL,
}

@Serializable
data class Habit(
    val id: Long = 0,
    val title: String,
    val description: String,
    val time: LocalDateTime,
    val days: Set<DayOfWeek>,
    val index: Int,
    val reminder: Boolean,
    val scheduleMode: ScheduleMode = ScheduleMode.WEEKDAYS,
    val intervalDays: Int = 1,
    val startDate: LocalDate? = null,
) {
    val effectiveStartDate: LocalDate get() = startDate ?: time.date
}

fun Habit.isEligible(date: LocalDate): Boolean = when (scheduleMode) {
    ScheduleMode.WEEKDAYS -> date.dayOfWeek in days && date >= effectiveStartDate
    ScheduleMode.INTERVAL -> {
        val diff = effectiveStartDate.daysUntil(date)
        diff >= 0 && diff % intervalDays == 0
    }
}
