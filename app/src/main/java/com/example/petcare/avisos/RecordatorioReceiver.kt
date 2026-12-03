package com.example.petcare.avisos

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.petcare.model.BaseDatos
import com.example.petcare.negocio.HorarioRecordatorios

class RecordatorioReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getLongExtra("RECORDATORIO_ID", 0)
        val hora = intent.getStringExtra("HORA") ?: return
        val pendiente = goAsync()
        Thread {
            try { procesar(context.applicationContext, id, hora) }
            finally { pendiente?.finish() }
        }.start()
    }

    fun procesar(context: Context, id: Long, hora: String) {
        try {
            val avisos = AvisosRecordatorios(context)
            if (!avisos.permitidos()) return
            BaseDatos(context).use { bd ->
                val recordatorio = bd.buscarRecordatorio(id) ?: return
                if (recordatorio.cumplido || recordatorio.hora != hora) return
                val ahora = System.currentTimeMillis()
                if (bd.registrarEnvio(id, ahora, HorarioRecordatorios.inicioDia(ahora))) {
                    avisos.mostrar(recordatorio)
                }
                if (recordatorio.repetir) {
                    val actualizado = bd.buscarRecordatorio(id) ?: return
                    ProgramadorRecordatorios(context).programar(actualizado)
                }
            }
        } catch (error: Exception) {
            Log.e("PetCare", "No se pudo mostrar el recordatorio", error)
        }
    }
}
