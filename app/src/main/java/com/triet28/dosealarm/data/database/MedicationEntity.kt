package com.triet28.dosealarm.data.database

import androidx.room.PrimaryKey
import com.triet28.dosealarm.domain.model.MedicalForm

data class MedicationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val amount: Int?,
    val stockCount: Int?,
    val stockThreshold: Int?,
    val form: String?
)
