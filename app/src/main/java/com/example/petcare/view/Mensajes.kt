package com.example.petcare.view

import com.example.petcare.R
import com.example.petcare.negocio.Resultado

object Mensajes {
    fun recurso(resultado: Resultado): Int {
        return when (resultado) {
            Resultado.OK -> R.string.guardado
            Resultado.NOMBRE_INVALIDO -> R.string.nombre_invalido
            Resultado.ESPECIE_INVALIDA -> R.string.especie_invalida
            Resultado.RAZA_INVALIDA -> R.string.raza_invalida
            Resultado.PESO_INVALIDO -> R.string.peso_invalido
            Resultado.NOMBRE_DUPLICADO -> R.string.nombre_duplicado
            Resultado.DESCRIPCION_INVALIDA -> R.string.descripcion_invalida
            Resultado.HORA_INVALIDA -> R.string.hora_invalida
            Resultado.MASCOTA_REQUERIDA -> R.string.mascota_requerida
            Resultado.RECORDATORIOS_PENDIENTES -> R.string.tiene_pendientes
            Resultado.NO_ENCONTRADO -> R.string.no_encontrado
            Resultado.ERROR_BD -> R.string.error_bd
        }
    }
}
