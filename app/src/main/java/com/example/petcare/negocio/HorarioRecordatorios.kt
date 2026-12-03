package com.example.petcare.negocio

import java.util.Calendar
import java.util.TimeZone

object HorarioRecordatorios {
    fun inicioDia(ahora: Long, zona: TimeZone = TimeZone.getDefault()): Long {
        val fecha = Calendar.getInstance(zona)
        fecha.timeInMillis = ahora
        fecha.set(Calendar.HOUR_OF_DAY, 0)
        fecha.set(Calendar.MINUTE, 0)
        fecha.set(Calendar.SECOND, 0)
        fecha.set(Calendar.MILLISECOND, 0)
        return fecha.timeInMillis
    }

    fun proximaEjecucion(hora: String, ahora: Long, ultima: Long = 0,
                         zona: TimeZone = TimeZone.getDefault()): Long {
        val partes = hora.trim().split(":")
        val fecha = Calendar.getInstance(zona)
        fecha.timeInMillis = ahora
        fecha.set(Calendar.HOUR_OF_DAY, partes[0].toInt())
        fecha.set(Calendar.MINUTE, partes[1].toInt())
        fecha.set(Calendar.SECOND, 0)
        fecha.set(Calendar.MILLISECOND, 0)
        if (fecha.timeInMillis <= ahora || (ultima > 0 && ultima >= inicioDia(ahora, zona))) {
            fecha.add(Calendar.DAY_OF_YEAR, 1)
        }
        return fecha.timeInMillis
    }
}
