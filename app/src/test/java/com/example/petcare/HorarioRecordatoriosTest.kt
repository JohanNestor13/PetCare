package com.example.petcare

import com.example.petcare.negocio.HorarioRecordatorios
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar
import java.util.TimeZone

class HorarioRecordatoriosTest {
    private val zona = TimeZone.getTimeZone("America/Lima")
    private fun fecha(dia: Int, hora: Int, minuto: Int = 0): Long {
        val fecha = Calendar.getInstance(zona)
        fecha.clear()
        fecha.set(2026, Calendar.DECEMBER, dia, hora, minuto)
        return fecha.timeInMillis
    }

    @Test fun horaFuturaSeProgramaHoy() {
        assertEquals(fecha(3, 12), HorarioRecordatorios.proximaEjecucion("12:00", fecha(3, 10), 0, zona))
    }
    @Test fun horaPasadaSeProgramaManana() {
        assertEquals(fecha(4, 8), HorarioRecordatorios.proximaEjecucion("08:00", fecha(3, 10), 0, zona))
    }
    @Test fun mismaHoraNoSeDisparaOtraVez() {
        assertEquals(fecha(4, 10), HorarioRecordatorios.proximaEjecucion("10:00", fecha(3, 10), 0, zona))
    }
    @Test fun enviadoHoySeProgramaManana() {
        assertEquals(fecha(4, 12), HorarioRecordatorios.proximaEjecucion("12:00", fecha(3, 10), fecha(3, 9), zona))
    }
    @Test fun inicioDelDiaNoConservaHora() {
        assertEquals(fecha(3, 0), HorarioRecordatorios.inicioDia(fecha(3, 15, 23), zona))
    }
    @Test fun cambioDeMesConservaHoraLocal() {
        val inicio = fecha(31, 23)
        val esperado = Calendar.getInstance(zona)
        esperado.clear()
        esperado.set(2027, Calendar.JANUARY, 1, 8, 0)
        assertEquals(esperado.timeInMillis, HorarioRecordatorios.proximaEjecucion("08:00", inicio, 0, zona))
    }
}
