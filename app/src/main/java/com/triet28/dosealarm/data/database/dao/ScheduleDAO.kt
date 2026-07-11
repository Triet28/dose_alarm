package com.triet28.dosealarm.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.triet28.dosealarm.data.database.entity.ScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScheduleDAO {
    @Insert suspend fun insertSchedule(schedule: ScheduleEntity): Long
    @Update suspend fun updateSchedule(schedule: ScheduleEntity): Int
    @Delete suspend fun deleteSchedule(schedule: ScheduleEntity): Int

    @Query("SELECT * FROM schedules WHERE medicationId = :medicationId")
    fun observeAllSchedule(medicationId: Long): Flow<List<ScheduleEntity>>

    @Query("SELECT * FROM schedules ORDER BY startDate")
    suspend fun getAllSchedule(): List<ScheduleEntity>

    @Query("SELECT * FROM schedules WHERE id =:id ")
    suspend fun getScheduleById(id: Long): ScheduleEntity?

}