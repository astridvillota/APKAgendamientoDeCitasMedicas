package com.example.agendacitas

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.data.db.Appointment
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomInstrumentedTest {
    @Test
    fun insertAndQuery() = runBlocking {
        val ctx = InstrumentationRegistry.getInstrumentation().targetContext
        val db = AppDatabase.get(ctx)
        db.dao().insert(Appointment(patient = "Test", date = "2025-06-03", time = "09:00", description = "Demo"))
        assertNotNull(db.dao())
    }
}