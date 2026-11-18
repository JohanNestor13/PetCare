package com.example.petcare

import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio
import com.example.petcare.negocio.ReglasNegocio
import com.example.petcare.negocio.Resultado
import org.junit.Assert.assertEquals
import org.junit.Test

class ReglasNegocioTest {
    private val mascota = Mascota("Luna", "Gato", "Persa", 4.5, true)
    private val recordatorio = Recordatorio(1, "Vacuna anual", "08:30", false, false)

    @Test fun mascotaValida() { assertEquals(Resultado.OK, ReglasNegocio.validarMascota(mascota)) }
    @Test fun nombreVacio() { assertEquals(Resultado.NOMBRE_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(nombre = "  "))) }
    @Test fun nombreCorto() { assertEquals(Resultado.NOMBRE_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(nombre = "L"))) }
    @Test fun nombreLargo() { assertEquals(Resultado.NOMBRE_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(nombre = "L".repeat(51)))) }
    @Test fun razaVacia() { assertEquals(Resultado.RAZA_INVALIDA, ReglasNegocio.validarMascota(mascota.copy(raza = ""))) }
    @Test fun especieInvalida() { assertEquals(Resultado.ESPECIE_INVALIDA, ReglasNegocio.validarMascota(mascota.copy(especie = "Tigre"))) }
    @Test fun pesoCero() { assertEquals(Resultado.PESO_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(peso = 0.0))) }
    @Test fun pesoNegativo() { assertEquals(Resultado.PESO_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(peso = -1.0))) }
    @Test fun pesoNoNumerico() { assertEquals(Resultado.PESO_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(peso = Double.NaN))) }
    @Test fun pesoInfinito() { assertEquals(Resultado.PESO_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(peso = Double.POSITIVE_INFINITY))) }
    @Test fun pesoExcesivo() { assertEquals(Resultado.PESO_INVALIDO, ReglasNegocio.validarMascota(mascota.copy(peso = 200.1))) }
    @Test fun pesoLimite() { assertEquals(Resultado.OK, ReglasNegocio.validarMascota(mascota.copy(peso = 200.0))) }
    @Test fun recordatorioValido() { assertEquals(Resultado.OK, ReglasNegocio.validarRecordatorio(recordatorio)) }
    @Test fun recordatorioSinMascota() { assertEquals(Resultado.MASCOTA_REQUERIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(mascotaId = 0))) }
    @Test fun descripcionVacia() { assertEquals(Resultado.DESCRIPCION_INVALIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(descripcion = "  "))) }
    @Test fun horaVacia() { assertEquals(Resultado.HORA_INVALIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(hora = ""))) }
    @Test fun horaFueraDeRango() { assertEquals(Resultado.HORA_INVALIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(hora = "24:00"))) }
    @Test fun minutoFueraDeRango() { assertEquals(Resultado.HORA_INVALIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(hora = "08:60"))) }
    @Test fun horaSinCeroInicial() { assertEquals(Resultado.HORA_INVALIDA, ReglasNegocio.validarRecordatorio(recordatorio.copy(hora = "8:30"))) }
    @Test fun horaLimite() { assertEquals(Resultado.OK, ReglasNegocio.validarRecordatorio(recordatorio.copy(hora = "23:59"))) }
    @Test fun bloquearBorradoConPendientes() { assertEquals(Resultado.RECORDATORIOS_PENDIENTES, ReglasNegocio.validarEliminacion(1)) }
    @Test fun permitirBorradoSinPendientes() { assertEquals(Resultado.OK, ReglasNegocio.validarEliminacion(0)) }
}
