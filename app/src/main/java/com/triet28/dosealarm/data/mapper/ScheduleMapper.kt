package com.triet28.dosealarm.data.mapper

import com.triet28.dosealarm.data.database.ScheduleEntity
import com.triet28.dosealarm.domain.model.Recurrence
import com.triet28.dosealarm.domain.model.Schedule
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

private fun recurrenceFrom(type: String, data: String?) : Recurrence = when (type) {
    "Daily" -> Recurrence.Daily
    "Every N Days" -> Recurrence.EveryNDays(data!!.toInt())
    "Days of Week" -> Recurrence.DaysOfWeek(
        data!!
            .split(",")
            .map { DayOfWeek.valueOf(it) }
            .toSet()
    )

    "Even Days" -> Recurrence.EvenDaysOfMonth
    "Odd Days" -> Recurrence.OddDaysOfMonth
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
    is Recurrence.Daily           -> "Daily" to null
    is Recurrence.EveryNDays      -> "Every N Days" to interval.toString()
    is Recurrence.DaysOfWeek      -> "Days of Week" to days.joinToString(",") { it.name }
    is Recurrence.EvenDaysOfMonth -> "Even Days" to null
    is Recurrence.OddDaysOfMonth  -> "Odd Days" to null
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