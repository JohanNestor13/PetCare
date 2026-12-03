package com.example.petcare.negocio

import android.content.Context
import com.example.petcare.avisos.ProgramadorRecordatorios
import android.util.Log
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteException
import com.example.petcare.model.BaseDatos
import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio

class PetCareServicio(context: Context, private val nombreBase: String = "petcare.db") {
    private val contexto = context.applicationContext

    fun listarMascotas(): ArrayList<Mascota> {
        BaseDatos(contexto, nombreBase).use { bd -> return bd.listarMascotas() }
    }

    fun buscarMascota(id: Long): Mascota? {
        BaseDatos(contexto, nombreBase).use { bd -> return bd.buscarMascota(id) }
    }

    fun guardarMascota(mascota: Mascota): Resultado {
        val resultado = ReglasNegocio.validarMascota(mascota)
        if (resultado != Resultado.OK) return resultado
        try {
            BaseDatos(contexto, nombreBase).use { bd ->
                if (bd.nombreOcupado(mascota.nombre, mascota.id)) return Resultado.NOMBRE_DUPLICADO
                if (!bd.guardarMascota(mascota)) return Resultado.NO_ENCONTRADO
                return Resultado.OK
            }
        } catch (error: SQLiteConstraintException) {
            return Resultado.NOMBRE_DUPLICADO
        } catch (error: SQLiteException) {
            return Resultado.ERROR_BD
        }
    }

    fun eliminarMascota(id: Long): Resultado {
        try {
            BaseDatos(contexto, nombreBase).use { bd ->
                val regla = ReglasNegocio.validarEliminacion(bd.contarPendientes(id))
                if (regla != Resultado.OK) return regla
                // La transacción vuelve a comprobar la restricción antes de borrar.
                return when (bd.eliminarMascota(id)) {
                    1 -> Resultado.OK
                    2 -> Resultado.RECORDATORIOS_PENDIENTES
                    else -> Resultado.NO_ENCONTRADO
                }
            }
        } catch (error: SQLiteException) {
            return Resultado.ERROR_BD
        }
    }

    fun listarRecordatorios(): ArrayList<Recordatorio> {
        BaseDatos(contexto, nombreBase).use { bd -> return bd.listarRecordatorios() }
    }

    fun buscarRecordatorio(id: Long): Recordatorio? {
        BaseDatos(contexto, nombreBase).use { bd -> return bd.buscarRecordatorio(id) }
    }

    fun guardarRecordatorio(recordatorio: Recordatorio): Resultado {
        val resultado = ReglasNegocio.validarRecordatorio(recordatorio)
        if (resultado != Resultado.OK) return resultado
        try {
            BaseDatos(contexto, nombreBase).use { bd ->
                if (bd.buscarMascota(recordatorio.mascotaId) == null) return Resultado.MASCOTA_REQUERIDA
                if (!bd.guardarRecordatorio(recordatorio.copy(ultimaNotificacion = 0))) return Resultado.NO_ENCONTRADO
            }
            actualizarAvisos()
            return Resultado.OK
        } catch (error: SQLiteException) {
            return Resultado.ERROR_BD
        }
    }

    fun eliminarRecordatorio(id: Long): Resultado {
        try {
            BaseDatos(contexto, nombreBase).use { bd ->
                if (bd.eliminarRecordatorio(id)) {
                    if (nombreBase == "petcare.db") ProgramadorRecordatorios(contexto).cancelar(id)
                    return Resultado.OK
                }
                return Resultado.NO_ENCONTRADO
            }
        } catch (error: SQLiteException) {
            return Resultado.ERROR_BD
        }
    }

    private fun actualizarAvisos() {
        if (nombreBase != "petcare.db") return
        try { ProgramadorRecordatorios(contexto).reprogramarTodo() }
        catch (error: Exception) { Log.e("PetCare", "Datos guardados; no se pudieron programar los avisos", error) }
    }

}
