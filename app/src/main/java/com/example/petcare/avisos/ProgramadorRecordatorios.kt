package com.example.petcare.avisos

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.petcare.model.BaseDatos
import com.example.petcare.model.Recordatorio
import com.example.petcare.negocio.HorarioRecordatorios

class ProgramadorRecordatorios(context: Context) {
    private val contexto = context.applicationContext

    private fun accion(id: Long, hora: String = ""): PendingIntent {
        val intent = Intent(contexto, RecordatorioReceiver::class.java)
        intent.data = Uri.parse("petcare://recordatorio/$id")
        intent.putExtra("RECORDATORIO_ID", id)
        intent.putExtra("HORA", hora)
        return PendingIntent.getBroadcast(contexto, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    fun programar(recordatorio: Recordatorio) {
        val alarmas = contexto.getSystemService(AlarmManager::class.java)
        val pendiente = accion(recordatorio.id, recordatorio.hora)
        alarmas.cancel(pendiente)
        if (recordatorio.cumplido) {
            AvisosRecordatorios(contexto).cancelar(recordatorio.id)
            return
        }
        if (!recordatorio.repetir && recordatorio.ultimaNotificacion > 0) return
        val momento = HorarioRecordatorios.proximaEjecucion(recordatorio.hora,
            System.currentTimeMillis(), recordatorio.ultimaNotificacion)
        alarmas.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, momento, pendiente)
    }

    fun cancelar(id: Long) {
        contexto.getSystemService(AlarmManager::class.java).cancel(accion(id))
        AvisosRecordatorios(contexto).cancelar(id)
    }

    fun reprogramarTodo() {
        BaseDatos(contexto).use { bd ->
            for (recordatorio in bd.listarRecordatorios()) programar(recordatorio)
        }
    }
}
