package com.triet28.dosealarm.data.mapper

import com.triet28.dosealarm.data.database.entity.DoseEntity
import com.triet28.dosealarm.domain.model.Dose
import java.time.LocalDateTime

fun DoseEntity.toDomain() : Dose = Dose(
    id = id,
    scheduleId = scheduleId,
    plannedAt = LocalDateTime.parse(plannedAt),
    status = status,
    resolvedAt = resolvedAt?.let { LocalDateTime.parse(resolvedAt) }
)

fun Dose.toEntity() : DoseEntity = DoseEntity(
    id = id,
    scheduleId = scheduleId,
    plannedAt = plannedAt.toString(),
    status = status,
    resolvedAt = resolvedAt?.toString()
)