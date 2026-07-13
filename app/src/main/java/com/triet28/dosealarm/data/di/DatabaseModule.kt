package com.triet28.dosealarm.data.di

import android.content.Context
import androidx.room.Room
import com.triet28.dosealarm.data.database.AppDatabase
import com.triet28.dosealarm.data.database.dao.DoseDAO
import com.triet28.dosealarm.data.database.dao.MedicationDAO
import com.triet28.dosealarm.data.database.dao.ScheduleDAO
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "dosealarm.db").build()

    @Provides fun provideMedicationDao(db: AppDatabase): MedicationDAO = db.medicationDao()
    @Provides fun provideScheduleDao(db: AppDatabase): ScheduleDAO = db.scheduleDao()
    @Provides fun provideDoseDao(db: AppDatabase): DoseDAO = db.doseDao()
}