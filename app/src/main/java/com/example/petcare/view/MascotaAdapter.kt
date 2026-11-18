package com.example.petcare.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.model.Mascota

class MascotaAdapter(
    private val mascotas: List<Mascota>,
    private val alSeleccionar: (Mascota) -> Unit
) : RecyclerView.Adapter<MascotaAdapter.ViewHolder>() {

    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvNombre: TextView = vista.findViewById(R.id.tvFilaNombre)
        val tvDatos: TextView = vista.findViewById(R.id.tvFilaDatos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mascota, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mascota = mascotas[position]
        val contexto = holder.itemView.context
        holder.tvNombre.text = mascota.nombre
        holder.tvDatos.text = contexto.getString(R.string.datos_fila, mascota.especie, mascota.raza)

        holder.itemView.setOnClickListener {
            alSeleccionar(mascota)
        }
    }

    override fun getItemCount(): Int {
        return mascotas.size
    }
}
