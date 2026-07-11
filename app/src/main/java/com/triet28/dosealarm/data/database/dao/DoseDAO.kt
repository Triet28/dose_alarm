package com.triet28.dosealarm.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.triet28.dosealarm.data.database.entity.DoseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DoseDAO {
    @Insert
    suspend fun insertAll(doses: List<DoseEntity>)
    @Update
    suspend fun update(dose: DoseEntity): Int
    @Delete
    suspend fun delete(dose: DoseEntity): Int


    @Query(
        "SELECT * FROM doses " +
            "WHERE plannedAt>= :startTime AND plannedAt <= :endTime " +
            "ORDER BY plannedAt"
    )
    fun observeDose(startTime: String, endTime:String): Flow<List<DoseEntity>>

    //delete dose of a schedule that still has scheduled status
    @Query(
        value = "DELETE FROM doses" +
                " WHERE scheduleId = :scheduleId AND status = 'SCHEDULED' AND plannedAt > :now"
    )
    suspend fun deleteFutureSchedule(scheduleId: Long, now: String): Int

    //get overdose dose to mark them as MISSED
    @Query(
        "SELECT * FROM doses" +
                " WHERE status IN ('SCHEDULED','NOTIFIED') " +
                "AND plannedAt< :now"
    )
    suspend fun getOverdue(now:String): List<DoseEntity>

    //get the doses' plannedAt timestamps of a schedule
    @Query(
        "SELECT plannedAt FROM doses " +
                "WHERE scheduleId = :scheduleId"
    )
    suspend fun getPlannedAtBySchedule(scheduleId:Long): List<String>

    @Query(
        "SELECT * FROM doses" +
                " WHERE id = :id"
    )
    suspend fun getDoseById(id: Long): DoseEntity?
}