package com.example.petcare.view

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.controller.DetalleMascotaActivity
import com.example.petcare.model.Mascota

class MascotaAdapter(private val lista: List<Mascota>) :
    RecyclerView.Adapter<MascotaAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvNombre: TextView = v.findViewById(R.id.tvFilaNombre)
        val tvDatos: TextView = v.findViewById(R.id.tvFilaDatos)
        val tvEstado: TextView = v.findViewById(R.id.tvFilaEstado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_mascota, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val m = lista[position]
        holder.tvNombre.text = m.nombre
        holder.tvDatos.text = "${m.especie} (${m.raza}) - ${m.peso} kg"
        holder.tvEstado.text = "${m.notas} | Ración: ${m.alimentacion}"

        holder.itemView.setOnClickListener {
            val ctx = holder.itemView.context
            val i = Intent(ctx, DetalleMascotaActivity::class.java)
            i.putExtra("MASCOTA_OBJ", m)
            ctx.startActivity(i)
        }
    }

    override fun getItemCount(): Int = lista.size
}