package com.triet28.dosealarm.domain.model

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

data class Schedule(
    val id: Long,
    val medicationId: Long,
    val time: LocalTime,
    val recurrence: Recurrence,
    val startDate: LocalDate,
    val endDate: LocalDate?,
    val dosage: Int
)

sealed interface Recurrence {
    data object Daily : Recurrence
    data object EvenDaysOfMonth: Recurrence
    data object OddDaysOfMonth: Recurrence
    data class EveryNDays(val interval:Int) : Recurrence
    data class DaysOfWeek(val days: Set<DayOfWeek>) : Recurrence
}