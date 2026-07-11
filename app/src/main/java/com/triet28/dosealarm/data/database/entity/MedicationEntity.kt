package com.triet28.dosealarm.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.triet28.dosealarm.domain.model.MedicalForm

@Entity(tableName = "medications")
data class MedicationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val amount: String?,
    val stockCount: Int?,
    val stockThreshold: Int?,
    val form: MedicalForm?
)

