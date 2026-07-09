package com.triet28.dosealarm.data.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index
import androidx.room.TypeConverter
import com.triet28.dosealarm.domain.model.DoseStatus

@Entity(
    tableName = "doses",
    foreignKeys = [ForeignKey(
        entity = ScheduleEntity::class,
        parentColumns = ["id"],
        childColumns = ["scheduleId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("scheduleId")]
)

data class DoseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val scheduleAt: Long,
    val plannedAt: Long,
    val status: DoseStatus,
    val resolvedAt: Long
)

class Converters {
    @TypeConverter
    fun fromStatus(s: DoseStatus): String = s.name
    @TypeConverter fun toStatus(s: String): DoseStatus = DoseStatus.valueOf(s)
}