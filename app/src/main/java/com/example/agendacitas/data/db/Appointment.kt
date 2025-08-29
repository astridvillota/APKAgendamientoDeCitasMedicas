package com.example.agendacitas.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class Appointment(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patient: String,
    val date: String,
    val time: String,
    val description: String
)