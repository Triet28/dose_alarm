package com.triet28.dosealarm.domain.model

import java.time.LocalDateTime

data class Dose(
    val id: Long,
    val scheduleId: Long,
    val plannedAt: LocalDateTime,
    val status: DoseStatus,
    val resolvedAt: LocalDateTime?
)

enum class DoseStatus(val isFinal: Boolean){
    SCHEDULED(false),
    NOTIFIED(false),
    TAKEN(true),
    SKIPPED(true),
    MISSED(true);

    fun canTransitionTo(target: DoseStatus): Boolean = when (this) {
        SCHEDULED -> target == NOTIFIED
        NOTIFIED  -> target == TAKEN || target == SKIPPED || target == MISSED
        else      -> false
    }
}
