package com.example.app_sstr.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.app_sstr.R

class EstadosAdapter(private val estados:List<EstadosCategorias>):RecyclerView.Adapter<EstadosViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstadosViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_estados,parent,false)
        return EstadosViewHolder(view)
    }

    override fun onBindViewHolder(holder: EstadosViewHolder, position: Int) {
        holder.render(estados[position])
    }

    override fun getItemCount() = estados.size

}