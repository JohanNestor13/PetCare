package com.example.petcare.negocio

import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio

enum class Resultado {
    OK, NOMBRE_INVALIDO, ESPECIE_INVALIDA, RAZA_INVALIDA, PESO_INVALIDO,
    NOMBRE_DUPLICADO, DESCRIPCION_INVALIDA, HORA_INVALIDA, MASCOTA_REQUERIDA,
    RECORDATORIOS_PENDIENTES, NO_ENCONTRADO, ERROR_BD
}

object ReglasNegocio {
    fun validarMascota(mascota: Mascota): Resultado {
        if (mascota.nombre.trim().length !in 2..50) return Resultado.NOMBRE_INVALIDO
        if (mascota.especie !in listOf("Perro", "Gato", "Ave", "Conejo")) return Resultado.ESPECIE_INVALIDA
        if (mascota.raza.trim().length !in 2..60) return Resultado.RAZA_INVALIDA
        if (!mascota.peso.isFinite() || mascota.peso <= 0 || mascota.peso > 200) return Resultado.PESO_INVALIDO
        return Resultado.OK
    }

    fun validarRecordatorio(recordatorio: Recordatorio): Resultado {
        if (recordatorio.mascotaId <= 0) return Resultado.MASCOTA_REQUERIDA
        if (recordatorio.descripcion.trim().length !in 3..120) return Resultado.DESCRIPCION_INVALIDA
        if (!recordatorio.hora.trim().matches(Regex("([01][0-9]|2[0-3]):[0-5][0-9]"))) {
            return Resultado.HORA_INVALIDA
        }
        return Resultado.OK
    }

    fun validarEliminacion(pendientes: Int): Resultado {
        if (pendientes > 0) return Resultado.RECORDATORIOS_PENDIENTES
        return Resultado.OK
    }
}
