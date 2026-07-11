package com.triet28.dosealarm.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.triet28.dosealarm.data.database.entity.MedicationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicationDAO {
    @Insert
    suspend fun insertMedication(medication: MedicationEntity): Long
    @Update
    suspend fun updateMedication(medication: MedicationEntity): Int
    @Delete
    suspend fun deleteMedication(medication: MedicationEntity): Int

    @Query("SELECT * FROM medications ORDER BY name")
    fun observeAllMedication(): Flow<List<MedicationEntity>>

    @Query("SELECT * FROM medications WHERE id = :id")
    suspend fun getMedicationById(id: Long): MedicationEntity?
}