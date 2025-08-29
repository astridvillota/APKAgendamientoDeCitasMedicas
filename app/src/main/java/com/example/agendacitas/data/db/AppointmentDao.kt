package com.example.agendacitas.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    @Insert
    suspend fun insert(app: Appointment)

    @Query("SELECT * FROM appointments ORDER BY date, time")
    fun all(): Flow<List<Appointment>>
}