package com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajosViewHolder
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo

public class TrabajosAdapter(private var listaTrabajos: List<entidadTrabajo>, private val onTerminarClick: (entidadTrabajo) -> Unit) : RecyclerView.Adapter<TrabajosViewHolder>() {

    private var tipoMap: Map<Int, String> = emptyMap()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrabajosViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trabajo, parent, false)
        return TrabajosViewHolder(view)
    }

    override fun onBindViewHolder(holder: TrabajosViewHolder, position: Int) {
        val trabajo = listaTrabajos[position]
        val nombreTipo = tipoMap[trabajo.id_tipo] ?: "Tipo Desconocido"
        holder.render(trabajo, nombreTipo)
        holder.btn_terminado.setOnClickListener {
            onTerminarClick(trabajo)
        }
    }

    override fun getItemCount(): Int = listaTrabajos.size

    fun setListaTrabajos(nuevaLista: List<entidadTrabajo>, tipoMap: Map<Int, String>) {
        this.listaTrabajos = nuevaLista
        this.tipoMap = tipoMap
        notifyDataSetChanged()
    }

}