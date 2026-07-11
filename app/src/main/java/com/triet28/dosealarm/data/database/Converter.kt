package com.triet28.dosealarm.data.database

import androidx.room.TypeConverter
import com.triet28.dosealarm.domain.model.DoseStatus
import com.triet28.dosealarm.domain.model.MedicalForm

class Converters {
    @TypeConverter
    fun fromStatus(s: DoseStatus): String = s.name
    @TypeConverter fun toStatus(s: String): DoseStatus = DoseStatus.valueOf(s)

    @TypeConverter fun fromForm(f: MedicalForm?): String? = f?.name
    @TypeConverter fun toForm(s: String?): MedicalForm? = s?.let { MedicalForm.valueOf(it) }
}