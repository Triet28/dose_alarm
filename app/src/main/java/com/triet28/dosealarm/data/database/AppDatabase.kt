package com.triet28.dosealarm.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.triet28.dosealarm.data.database.dao.DoseDAO
import com.triet28.dosealarm.data.database.dao.MedicationDAO
import com.triet28.dosealarm.data.database.dao.ScheduleDAO
import com.triet28.dosealarm.data.database.entity.DoseEntity
import com.triet28.dosealarm.data.database.entity.MedicationEntity
import com.triet28.dosealarm.data.database.entity.ScheduleEntity

@Database(
    entities = [
        MedicationEntity::class,
        ScheduleEntity::class,
        DoseEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun medicationDao(): MedicationDAO
    abstract fun scheduleDao(): ScheduleDAO
    abstract fun doseDao(): DoseDAO
}