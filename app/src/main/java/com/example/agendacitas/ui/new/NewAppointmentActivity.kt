package com.example.agendacitas.ui.new

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.data.db.Appointment
import com.example.agendacitas.databinding.ActivityNewAppointmentBinding
import kotlinx.coroutines.launch

class NewAppointmentActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewAppointmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewAppointmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.get(this)

        binding.btnGuardar.setOnClickListener {
            val a = Appointment(
                patient = binding.etPaciente.text.toString(),
                date = binding.etFecha.text.toString(),
                time = binding.etHora.text.toString(),
                description = binding.etDescripcion.text.toString()
            )
            lifecycleScope.launch {
                db.dao().insert(a)
                Toast.makeText(this@NewAppointmentActivity, "Cita guardada", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}