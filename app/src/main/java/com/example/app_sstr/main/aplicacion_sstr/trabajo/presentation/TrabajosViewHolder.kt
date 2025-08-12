package com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation

import android.view.View
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo

class TrabajosViewHolder(view: View): RecyclerView.ViewHolder(view) {
    private val tvDetalle: TextView = view.findViewById(R.id.tvDetalle)
    private val tvEstado: TextView = view.findViewById(R.id.tvEstado)
    private val tvFechaEntrega: TextView = view.findViewById(R.id.tv_fecha_entrega)

    val btn_terminado = view.findViewById<AppCompatButton>(R.id.btn_terminado)

    fun render(trabajo: entidadTrabajo, nombreTipo: String) {
        tvDetalle.text = nombreTipo
        tvEstado.text = trabajo.estado
        tvFechaEntrega.text = trabajo.fechaentrega

        btn_terminado.visibility = if (trabajo.estado == "Entregado") View.GONE else View.VISIBLE
    }
}