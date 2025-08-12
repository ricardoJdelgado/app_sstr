package com.example.app_sstr.main

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.app_sstr.R

class EstadosViewHolder(view: View): RecyclerView.ViewHolder(view) {

    private val tvEstadoName: TextView = view.findViewById(R.id.tv_estadoName)
    private val diveder: View = view.findViewById(R.id.divider)

    fun render(estadosCategori: EstadosCategorias){
        when(estadosCategori){
            EstadosCategorias.PendientePrueba -> {
                tvEstadoName.text = "Pendiente Prueba"
                diveder.setBackgroundColor(
                    ContextCompat.getColor(diveder.context, R.color.Sstr1)
                )
            }
            EstadosCategorias.EnTrabajo -> {
                tvEstadoName.text = "En trabajo"
                diveder.setBackgroundColor(
                    ContextCompat.getColor(diveder.context, R.color.Sstr2)
                )
            }
            EstadosCategorias.Terminado -> {
                tvEstadoName.text = "Terminado"
                diveder.setBackgroundColor(
                    ContextCompat.getColor(diveder.context, R.color.Sstr4)
                )
            }

        }
    }
}