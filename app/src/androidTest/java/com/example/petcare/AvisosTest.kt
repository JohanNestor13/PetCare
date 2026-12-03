package com.example.petcare

import android.Manifest
import android.app.Notification
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.petcare.avisos.AvisosRecordatorios
import com.example.petcare.avisos.RecordatorioReceiver
import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio
import com.example.petcare.negocio.PetCareServicio
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class AvisosTest {
    private lateinit var contexto: Context
    private lateinit var servicio: PetCareServicio
    private var mascotaId = 0L
    private var recordatorioId = 0L

    @Before fun preparar() {
        contexto = ApplicationProvider.getApplicationContext()
        if (Build.VERSION.SDK_INT >= 33) {
            InstrumentationRegistry.getInstrumentation().uiAutomation.grantRuntimePermission(
                contexto.packageName, Manifest.permission.POST_NOTIFICATIONS)
        }
        servicio = PetCareServicio(contexto)
        val nombre = "Prueba" + UUID.randomUUID().toString().take(8)
        servicio.guardarMascota(Mascota(nombre, "Gato", "Mestizo", 4.0, true))
        mascotaId = servicio.listarMascotas().first { it.nombre == nombre }.id
        servicio.guardarRecordatorio(Recordatorio(mascotaId, "Aviso final de prueba", "10:00", false, false))
        recordatorioId = servicio.listarRecordatorios().first { it.mascotaId == mascotaId }.id
    }

    @After fun limpiar() {
        if (recordatorioId > 0) servicio.eliminarRecordatorio(recordatorioId)
        if (mascotaId > 0) servicio.eliminarMascota(mascotaId)
    }

    private fun avisoVisible(): Boolean {
        return contexto.getSystemService(NotificationManager::class.java).activeNotifications.any {
            it.tag == recordatorioId.toString() &&
                it.notification.extras.getString(Notification.EXTRA_TEXT) == "Aviso final de prueba"
        }
    }

    private fun esperarAviso(visible: Boolean) {
        for (intento in 1..20) {
            if (avisoVisible() == visible) return
            Thread.sleep(100)
        }
        assertEquals(visible, avisoVisible())
    }

    private fun capturarAviso() {
        val inicio = android.content.Intent(contexto,
            com.example.petcare.controller.MainActivity::class.java)
        inicio.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
        contexto.startActivity(inicio)
        Thread.sleep(1200)
        val automatizacion = InstrumentationRegistry.getInstrumentation().uiAutomation
        automatizacion.executeShellCommand("cmd statusbar expand-notifications").use { salida ->
            java.io.FileInputStream(salida.fileDescriptor).use { it.readBytes() }
        }
        Thread.sleep(5000)
        automatizacion.executeShellCommand("screencap -p /sdcard/Pictures/PetCareFinal-aviso.png").use { salida ->
            java.io.FileInputStream(salida.fileDescriptor).use { it.readBytes() }
        }
        automatizacion.executeShellCommand("cmd statusbar collapse").close()
    }

    private fun entregar() {
        RecordatorioReceiver().procesar(contexto, recordatorioId, "10:00")
    }

    @Test fun receptorPublicaNotificacionReal() {
        assertTrue(AvisosRecordatorios(contexto).permitidos())
        entregar()
        esperarAviso(true)
        capturarAviso()
        assertTrue(servicio.buscarRecordatorio(recordatorioId)!!.ultimaNotificacion > 0)
    }

    @Test fun marcarCumplidoRetiraLaNotificacion() {
        entregar()
        val recordatorio = servicio.buscarRecordatorio(recordatorioId)!!
        servicio.guardarRecordatorio(recordatorio.copy(cumplido = true))
        esperarAviso(false)
    }

    @Test fun eliminarRetiraLaNotificacion() {
        entregar()
        servicio.eliminarRecordatorio(recordatorioId)
        esperarAviso(false)
    }

    @Test fun mensajeDeHorarioAnteriorNoSeEntrega() {
        RecordatorioReceiver().procesar(contexto, recordatorioId, "09:00")
        esperarAviso(false)
        assertEquals(0L, servicio.buscarRecordatorio(recordatorioId)!!.ultimaNotificacion)
    }
}
