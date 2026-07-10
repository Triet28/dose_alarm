package com.triet28.dosealarm.data.mapper

import com.triet28.dosealarm.data.database.MedicationEntity
import com.triet28.dosealarm.domain.model.MedicalForm
import com.triet28.dosealarm.domain.model.Medication


fun MedicationEntity.toDomain(): Medication = Medication(
    id = id,
    name = name,
    amount = amount,
    stockCount = stockCount,
    stockThreshold = stockThreshold,
    form = form
)

fun Medication.toEntity() : MedicationEntity = MedicationEntity(
    id = id,
    name = name,
    amount = amount,
    stockCount = stockCount,
    stockThreshold = stockThreshold,
    form = form
)