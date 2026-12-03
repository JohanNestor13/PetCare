package com.example.petcare.avisos

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.petcare.R
import com.example.petcare.controller.DetalleMascotaActivity
import com.example.petcare.model.Recordatorio

class AvisosRecordatorios(private val contexto: Context) {
    companion object { const val CANAL = "recordatorios" }

    fun crearCanal() {
        val canal = NotificationChannel(CANAL, contexto.getString(R.string.canal_recordatorios),
            NotificationManager.IMPORTANCE_DEFAULT)
        contexto.getSystemService(NotificationManager::class.java).createNotificationChannel(canal)
    }

    fun permitidos(): Boolean {
        crearCanal()
        if (!NotificationManagerCompat.from(contexto).areNotificationsEnabled()) return false
        val canal = contexto.getSystemService(NotificationManager::class.java).getNotificationChannel(CANAL)
        return canal.importance != NotificationManager.IMPORTANCE_NONE
    }

    fun mostrar(recordatorio: Recordatorio): Boolean {
        if (!permitidos()) return false
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(contexto,
                Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return false
        val intent = Intent(contexto, DetalleMascotaActivity::class.java)
        intent.data = Uri.parse("petcare://mascota/${recordatorio.mascotaId}/aviso/${recordatorio.id}")
        intent.putExtra("MASCOTA_ID", recordatorio.mascotaId)
        val abrir = PendingIntent.getActivity(contexto, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val aviso = NotificationCompat.Builder(contexto, CANAL)
            .setSmallIcon(R.drawable.ic_notificacion)
            .setContentTitle(contexto.getString(R.string.titulo_aviso, recordatorio.nombreMascota))
            .setContentText(recordatorio.descripcion)
            .setStyle(NotificationCompat.BigTextStyle().bigText(recordatorio.descripcion))
            .setContentIntent(abrir).setAutoCancel(true).build()
        NotificationManagerCompat.from(contexto).notify(recordatorio.id.toString(), 0, aviso)
        return true
    }

    fun cancelar(id: Long) {
        NotificationManagerCompat.from(contexto).cancel(id.toString(), 0)
    }
}
