package com.triet28.dosealarm.data.mapper

import com.triet28.dosealarm.data.database.entity.ScheduleEntity
import com.triet28.dosealarm.domain.model.Recurrence
import com.triet28.dosealarm.domain.model.Schedule
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

private fun recurrenceFrom(type: String, data: String?) : Recurrence = when (type) {
    "DAILY" -> Recurrence.Daily
    "EVERY_N_DAYS" -> Recurrence.EveryNDays(data!!.toInt())
    "DAYS_OF_WEEK" -> Recurrence.DaysOfWeek(
        data!!
            .split(",")
            .map { DayOfWeek.valueOf(it) }
            .toSet()
    )
    "EVEN_DAYS" -> Recurrence.EvenDaysOfMonth
    "ODD_DAYS" -> Recurrence.OddDaysOfMonth
    else -> error("Unknown recurrence type: $type")
}
fun ScheduleEntity.toDomain(): Schedule = Schedule(
    id = id,
    medicationId = medicationId,
    time = LocalTime.parse(time),
    recurrence = recurrenceFrom(recurrenceType, recurrenceData),
    startDate = LocalDate.parse(startDate),
    endDate = endDate?.let { LocalDate.parse(it) },
    dosage = dosage
)

/////////////////////////////
private fun Recurrence.toTypeAndData(): Pair<String, String?> = when(this)  {
    is Recurrence.Daily           -> "DAILY" to null
    is Recurrence.EveryNDays      -> "EVERY_N_DAYS" to interval.toString()
    is Recurrence.DaysOfWeek      -> "DAYS_OF_WEEK" to days.joinToString(",") { it.name }
    is Recurrence.EvenDaysOfMonth -> "EVEN_DAYS" to null
    is Recurrence.OddDaysOfMonth  -> "ODD_DAYS" to null
}

fun Schedule.toEntity(): ScheduleEntity {
    val (type, data) = recurrence.toTypeAndData()
    return ScheduleEntity(
        id = id,
        medicationId = medicationId,
        time = time.toString(),
        recurrenceType = type,
        recurrenceData = data,
        startDate = startDate.toString(),
        endDate = endDate?.toString(),
        dosage = dosage
    )
}