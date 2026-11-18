package com.example.petcare

import android.content.Context
import android.database.sqlite.SQLiteConstraintException
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.petcare.model.BaseDatos
import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.negocio.Resultado
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PersistenciaTest {
    private lateinit var contexto: Context
    private lateinit var servicio: PetCareServicio
    private val nombreBase = "petcare_pruebas.db"

    @Before fun preparar() {
        contexto = ApplicationProvider.getApplicationContext()
        contexto.deleteDatabase(nombreBase)
        servicio = PetCareServicio(contexto, nombreBase)
    }

    @After fun limpiar() {
        contexto.deleteDatabase(nombreBase)
    }

    private fun mascota(): Mascota {
        assertEquals(Resultado.OK, servicio.guardarMascota(Mascota("Luna", "Gato", "Persa", 4.5, true)))
        return servicio.listarMascotas().first()
    }

    @Test fun crudMascota() {
        val original = mascota()
        assertTrue(original.id > 0)
        assertEquals(Resultado.OK, servicio.guardarMascota(original.copy(nombre = "Luna nueva", peso = 5.0)))
        assertEquals(5.0, servicio.buscarMascota(original.id)!!.peso, 0.0)
        assertEquals("Luna nueva", servicio.buscarMascota(original.id)!!.nombre)
        assertEquals(Resultado.OK, servicio.eliminarMascota(original.id))
        assertTrue(servicio.listarMascotas().isEmpty())
    }

    @Test fun crudRecordatorio() {
        val mascota = mascota()
        assertEquals(Resultado.OK, servicio.guardarRecordatorio(Recordatorio(mascota.id, "Vacuna", "08:30", false, false)))
        val recordatorio = servicio.listarRecordatorios().first()
        assertEquals("Luna", recordatorio.nombreMascota)
        assertEquals(Resultado.OK, servicio.guardarRecordatorio(recordatorio.copy(hora = "09:00", cumplido = true)))
        assertEquals("09:00", servicio.buscarRecordatorio(recordatorio.id)!!.hora)
        assertTrue(servicio.buscarRecordatorio(recordatorio.id)!!.cumplido)
        assertEquals(Resultado.OK, servicio.eliminarRecordatorio(recordatorio.id))
        assertTrue(servicio.listarRecordatorios().isEmpty())
    }

    @Test fun persisteAlCrearOtroServicio() {
        val mascota = mascota()
        val otro = PetCareServicio(contexto, nombreBase)
        assertEquals(mascota, otro.buscarMascota(mascota.id))
    }

    @Test fun nombreUnicoSinMayusculasNiEspaciosExternos() {
        mascota()
        assertEquals(Resultado.NOMBRE_DUPLICADO,
            servicio.guardarMascota(Mascota("  LUNA  ", "Perro", "Mestizo", 10.0, false)))
        assertEquals(1, servicio.listarMascotas().size)
    }

    @Test fun nombreUnicodeUnico() {
        assertEquals(Resultado.OK, servicio.guardarMascota(Mascota("LÚNA", "Gato", "Persa", 4.0, true)))
        assertEquals(Resultado.NOMBRE_DUPLICADO, servicio.guardarMascota(Mascota("lúna", "Gato", "Persa", 4.0, true)))
    }

    @Test fun editarSinCambiarNombreEsValido() {
        val mascota = mascota()
        assertEquals(Resultado.OK, servicio.guardarMascota(mascota.copy(peso = 5.0)))
        assertEquals(1, servicio.listarMascotas().size)
    }

    @Test fun pendientesBloqueanElBorrado() {
        val mascota = mascota()
        servicio.guardarRecordatorio(Recordatorio(mascota.id, "Consulta", "10:00", false, false))
        assertEquals(Resultado.RECORDATORIOS_PENDIENTES, servicio.eliminarMascota(mascota.id))
        assertNotNull(servicio.buscarMascota(mascota.id))
        assertEquals(1, servicio.listarRecordatorios().size)
    }

    @Test fun cumplidosPermitenBorradoEnCascada() {
        val mascota = mascota()
        servicio.guardarRecordatorio(Recordatorio(mascota.id, "Consulta", "10:00", false, true))
        assertEquals(Resultado.OK, servicio.eliminarMascota(mascota.id))
        assertTrue(servicio.listarMascotas().isEmpty())
        assertTrue(servicio.listarRecordatorios().isEmpty())
    }

    @Test fun sinMascotaNoGuardaRecordatorio() {
        assertEquals(Resultado.MASCOTA_REQUERIDA,
            servicio.guardarRecordatorio(Recordatorio(999, "Consulta", "10:00", false, false)))
        assertTrue(servicio.listarRecordatorios().isEmpty())
    }

    @Test fun horaInvalidaNoSeGuarda() {
        val mascota = mascota()
        assertEquals(Resultado.HORA_INVALIDA,
            servicio.guardarRecordatorio(Recordatorio(mascota.id, "Consulta", "25:00", false, false)))
        assertTrue(servicio.listarRecordatorios().isEmpty())
    }

    @Test(expected = SQLiteConstraintException::class)
    fun sqliteRechazaClaveForaneaInexistente() {
        BaseDatos(contexto, nombreBase).use { bd ->
            bd.guardarRecordatorio(Recordatorio(999, "Consulta", "10:00", false, false))
        }
    }

    @Test fun baseNuevaSinDatosFijos() {
        assertTrue(servicio.listarMascotas().isEmpty())
        assertTrue(servicio.listarRecordatorios().isEmpty())
    }
}
