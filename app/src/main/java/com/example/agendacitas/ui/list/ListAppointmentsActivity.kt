package com.example.agendacitas.ui.list

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agendacitas.data.db.AppDatabase
import com.example.agendacitas.databinding.ActivityListAppointmentsBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ListAppointmentsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListAppointmentsBinding
    private val adapter = AppointmentAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListAppointmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        val db = AppDatabase.get(this)
        lifecycleScope.launch {
            db.dao().all().collectLatest { list ->
                adapter.submit(list)
            }
        }
    }
}