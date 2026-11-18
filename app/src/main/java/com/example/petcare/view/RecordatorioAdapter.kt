package com.example.petcare.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.model.Recordatorio

class RecordatorioAdapter(
    private val lista: List<Recordatorio>,
    private val editar: (Recordatorio) -> Unit,
    private val eliminar: (Recordatorio) -> Unit
) : RecyclerView.Adapter<RecordatorioAdapter.ViewHolder>() {
    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val descripcion: TextView = vista.findViewById(R.id.tvRecordatorioDescripcion)
        val datos: TextView = vista.findViewById(R.id.tvRecordatorioDatos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_recordatorio, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recordatorio = lista[position]
        val contexto = holder.itemView.context
        val estado = contexto.getString(if (recordatorio.cumplido) R.string.estado_cumplido else R.string.estado_pendiente)
        holder.descripcion.text = recordatorio.descripcion
        holder.datos.text = contexto.getString(R.string.recordatorio_fila, recordatorio.nombreMascota, recordatorio.hora, estado)
        holder.itemView.setOnClickListener { editar(recordatorio) }
        holder.itemView.setOnLongClickListener {
            eliminar(recordatorio)
            true
        }
    }

    override fun getItemCount(): Int {
        return lista.size
    }
}
