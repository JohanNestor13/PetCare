package com.example.petcare.avisos

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class ReinicioReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action !in listOf(Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_TIME_CHANGED,
                Intent.ACTION_TIMEZONE_CHANGED, Intent.ACTION_MY_PACKAGE_REPLACED)) return
        val pendiente = goAsync()
        Thread {
            try { ProgramadorRecordatorios(context.applicationContext).reprogramarTodo() }
            catch (error: Exception) { Log.e("PetCare", "No se pudieron recuperar los avisos", error) }
            finally { pendiente?.finish() }
        }.start()
    }
}
