package com.triet28.dosealarm.domain.model

data class Dose(
    val id: Long,
    val scheduleAt: Long,
    val plannedAt: Long,
    val status: DoseStatus,
    val resolvedAt: Long
)

enum class DoseStatus{
    Scheduled,
    Notified,
    Taken,
    Skipped,
    Missed
}
