package com.triet28.dosealarm.data.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.triet28.dosealarm.data.database.dao.DoseDAO
import com.triet28.dosealarm.data.database.dao.MedicationDAO
import com.triet28.dosealarm.data.database.dao.ScheduleDAO
import org.junit.After
import org.junit.Before

abstract class BaseDatabaseTest {
    protected lateinit var db: AppDatabase
    protected lateinit var medicationDao: MedicationDAO
    protected lateinit var scheduleDao: ScheduleDAO
    protected lateinit var doseDao: DoseDAO

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()      // chỉ trong test
            .build()
        medicationDao = db.medicationDao()
        scheduleDao = db.scheduleDao()
        doseDao = db.doseDao()
    }

    @After
    fun closeDb() = db.close()
}