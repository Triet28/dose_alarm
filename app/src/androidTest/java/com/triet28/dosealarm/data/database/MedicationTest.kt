package com.triet28.dosealarm.data.database

import com.triet28.dosealarm.data.database.entity.MedicationEntity
import com.triet28.dosealarm.domain.model.MedicalForm
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MedicationTest : BaseDatabaseTest() {
    private fun medicationSample(
        name: String = "Panadol",
        amount: String? = "500mg",
        stockCount: Int? = 20,
        stockThreshold: Int? = 5,
        form: MedicalForm? = MedicalForm.PILL

    ) = MedicationEntity(
        name = name ,
        amount = amount,
        stockCount = stockCount,
        stockThreshold = stockThreshold,
        form = form
    )

    @Test
    fun insertMedicationCheck () = runBlocking {
        val id = medicationDao.insertMedication(medicationSample())
        assertEquals("Panadol", medicationDao.getMedicationById(id)!!.name)
    }

    @Test
    fun insertMedicationCheckAmount() = runBlocking {
        val id = medicationDao.insertMedication(medicationSample(amount = "100mg"))
        assertEquals("100mg",medicationDao.getMedicationById(id)!!.amount)
    }

    @Test
    fun insertMedicationCheckForm() = runBlocking {
        val id = medicationDao.insertMedication(medicationSample(form = MedicalForm.POWDER))
        assertEquals(MedicalForm.POWDER,medicationDao.getMedicationById(id)!!.form)
    }

    @Test
    fun insertMedicationWithNullField() = runBlocking {
        val id = medicationDao
            .insertMedication(
                medicationSample(
            amount = null,
            stockCount = null,
            stockThreshold = null,
            form = null
                )
        )
        val insertMedication = medicationDao.getMedicationById(id)!!
        assertNull(insertMedication.form)
        assertNull(insertMedication.amount)
        assertNull(insertMedication.stockCount)
        assertNull(insertMedication.stockThreshold)
    }

    @Test
    fun updateMedicationRow() = runBlocking {
        val id = medicationDao.insertMedication(medicationSample())
        val row = medicationDao.updateMedication(
            medicationDao.getMedicationById(id)!!.copy(name = "New Medicine")
        )
        assertEquals(1,row)
        assertEquals("New Medicine",medicationDao.getMedicationById(id)!!.name)
    }

    @Test
    fun deleteMedication() = runBlocking {
        val id = medicationDao.insertMedication(medicationSample())
        val row = medicationDao.deleteMedication(
            medicationDao.getMedicationById(id)!!
        )
        assertEquals(1,row)
        assertNull(medicationDao.getMedicationById(id))
    }

    @Test
    fun deleteNonExistentMedication() = runBlocking {
        assertEquals(
            0,medicationDao
            .deleteMedication(medicationSample()
                .copy(id = 9999)
            )
        )
    }

    @Test
    fun observeMedication() = runBlocking {
        medicationDao.insertMedication(medicationSample().copy(name = "Medicine 1"))
        medicationDao.insertMedication(medicationSample().copy(name = "Medicine 2"))
        val names = medicationDao.observeAllMedication().first().map { it.name }
        assertEquals(listOf("Medicine 1","Medicine 2"), names)
    }
}