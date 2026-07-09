package com.triet28.dosealarm.domain.model

data class Medication(
    val id: Long,
    val name: String,
    val amount: Int?,
    val stockCount: Int?,
    val stockThreshold: Int?,
    val form: MedicalForm?
)

enum class MedicalForm {
    Pill,
    Powder,
    Liquid,
    Topical;
}