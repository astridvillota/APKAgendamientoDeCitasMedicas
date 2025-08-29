package com.example.agendacitas.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.agendacitas.data.db.Appointment
import com.example.agendacitas.databinding.ItemAppointmentBinding

class AppointmentAdapter : RecyclerView.Adapter<AppointmentVH>() {
    private val data = mutableListOf<Appointment>()
    fun submit(list: List<Appointment>) {
        data.clear()
        data.addAll(list)
        notifyDataSetChanged()
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentVH {
        val binding = ItemAppointmentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AppointmentVH(binding)
    }
    override fun onBindViewHolder(holder: AppointmentVH, position: Int) = holder.bind(data[position])
    override fun getItemCount(): Int = data.size
}

class AppointmentVH(private val b: ItemAppointmentBinding) : RecyclerView.ViewHolder(b.root) {
    fun bind(a: Appointment) {
        b.tvTitulo.text = "${a.date} ${a.time} - ${a.patient}"
        b.tvSub.text = a.description
    }
}