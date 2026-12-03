package com.example.petcare.model

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.util.Locale

class BaseDatos(private val contexto: Context, nombreBase: String = "petcare.db") : SQLiteOpenHelper(contexto, nombreBase, null, 2) {

    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.setForeignKeyConstraintsEnabled(true)
    }

    override fun onCreate(db: SQLiteDatabase) {
        ejecutarScript(db, "01_estructura.sql")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) ejecutarScript(db, "03_migracion_v1_v2.sql")
    }

    private fun ejecutarScript(db: SQLiteDatabase, archivo: String) {
        val texto = contexto.assets.open(archivo).bufferedReader().use { it.readText() }
        for (instruccion in texto.split(";")) {
            if (instruccion.isNotBlank()) db.execSQL(instruccion.trim())
        }
    }

    private fun leerMascota(cursor: Cursor): Mascota {
        return Mascota(
            cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
            cursor.getString(cursor.getColumnIndexOrThrow("especie")),
            cursor.getString(cursor.getColumnIndexOrThrow("raza")),
            cursor.getDouble(cursor.getColumnIndexOrThrow("peso")),
            cursor.getInt(cursor.getColumnIndexOrThrow("vacunado")) == 1,
            cursor.getLong(cursor.getColumnIndexOrThrow("id"))
        )
    }

    fun listarMascotas(): ArrayList<Mascota> {
        val lista = ArrayList<Mascota>()
        readableDatabase.rawQuery("SELECT * FROM mascotas ORDER BY nombre_clave", null).use { cursor ->
            while (cursor.moveToNext()) {
                lista.add(leerMascota(cursor))
            }
        }
        return lista
    }

    fun buscarMascota(id: Long): Mascota? {
        readableDatabase.rawQuery("SELECT * FROM mascotas WHERE id = ?", arrayOf(id.toString())).use { cursor ->
            if (cursor.moveToFirst()) return leerMascota(cursor)
        }
        return null
    }

    fun nombreOcupado(nombre: String, idActual: Long): Boolean {
        val clave = nombre.trim().lowercase(Locale.ROOT)
        readableDatabase.rawQuery("SELECT id FROM mascotas WHERE nombre_clave = ? AND id != ?",
            arrayOf(clave, idActual.toString())).use { cursor ->
            return cursor.moveToFirst()
        }
    }

    fun guardarMascota(mascota: Mascota): Boolean {
        val valores = ContentValues()
        valores.put("nombre", mascota.nombre.trim())
        valores.put("nombre_clave", mascota.nombre.trim().lowercase(Locale.ROOT))
        valores.put("especie", mascota.especie)
        valores.put("raza", mascota.raza.trim())
        valores.put("peso", mascota.peso)
        valores.put("vacunado", mascota.vacunado)
        if (mascota.id == 0L) {
            return writableDatabase.insertOrThrow("mascotas", null, valores) > 0
        }
        return writableDatabase.update("mascotas", valores, "id = ?", arrayOf(mascota.id.toString())) == 1
    }

    fun contarPendientes(id: Long): Int {
        readableDatabase.rawQuery("SELECT COUNT(*) FROM recordatorios WHERE mascota_id = ? AND cumplido = 0",
            arrayOf(id.toString())).use { cursor ->
            cursor.moveToFirst()
            return cursor.getInt(0)
        }
    }

    fun eliminarMascota(id: Long): Int {
        val db = writableDatabase
        db.beginTransaction()
        try {
            db.rawQuery("SELECT id FROM recordatorios WHERE mascota_id = ? AND cumplido = 0 LIMIT 1",
                arrayOf(id.toString())).use { cursor ->
                if (cursor.moveToFirst()) return 2
            }
            val filas = db.delete("mascotas", "id = ?", arrayOf(id.toString()))
            db.setTransactionSuccessful()
            return filas
        } finally {
            db.endTransaction()
        }
    }

    private fun leerRecordatorio(cursor: Cursor): Recordatorio {
        return Recordatorio(
            cursor.getLong(cursor.getColumnIndexOrThrow("mascota_id")),
            cursor.getString(cursor.getColumnIndexOrThrow("descripcion")),
            cursor.getString(cursor.getColumnIndexOrThrow("hora")),
            cursor.getInt(cursor.getColumnIndexOrThrow("repetir")) == 1,
            cursor.getInt(cursor.getColumnIndexOrThrow("cumplido")) == 1,
            cursor.getLong(cursor.getColumnIndexOrThrow("id")),
            cursor.getString(cursor.getColumnIndexOrThrow("nombre_mascota")),
            cursor.getLong(cursor.getColumnIndexOrThrow("ultima_notificacion"))
        )
    }

    fun listarRecordatorios(): ArrayList<Recordatorio> {
        val lista = ArrayList<Recordatorio>()
        readableDatabase.rawQuery("""
            SELECT r.*, m.nombre AS nombre_mascota FROM recordatorios r
            INNER JOIN mascotas m ON m.id = r.mascota_id
            ORDER BY r.cumplido, r.hora, r.id
        """.trimIndent(), null).use { cursor ->
            while (cursor.moveToNext()) lista.add(leerRecordatorio(cursor))
        }
        return lista
    }

    fun buscarRecordatorio(id: Long): Recordatorio? {
        readableDatabase.rawQuery("""
            SELECT r.*, m.nombre AS nombre_mascota FROM recordatorios r
            INNER JOIN mascotas m ON m.id = r.mascota_id WHERE r.id = ?
        """.trimIndent(), arrayOf(id.toString())).use { cursor ->
            if (cursor.moveToFirst()) return leerRecordatorio(cursor)
        }
        return null
    }

    fun guardarRecordatorio(recordatorio: Recordatorio): Boolean {
        val valores = ContentValues()
        valores.put("mascota_id", recordatorio.mascotaId)
        valores.put("descripcion", recordatorio.descripcion.trim())
        valores.put("hora", recordatorio.hora.trim())
        valores.put("repetir", recordatorio.repetir)
        valores.put("cumplido", recordatorio.cumplido)
        valores.put("ultima_notificacion", recordatorio.ultimaNotificacion)
        if (recordatorio.id == 0L) {
            return writableDatabase.insertOrThrow("recordatorios", null, valores) > 0
        }
        return writableDatabase.update("recordatorios", valores, "id = ?", arrayOf(recordatorio.id.toString())) == 1
    }

    fun eliminarRecordatorio(id: Long): Boolean {
        return writableDatabase.delete("recordatorios", "id = ?", arrayOf(id.toString())) == 1
    }

    fun registrarEnvio(id: Long, ahora: Long, inicioDia: Long): Boolean {
        val valores = ContentValues()
        valores.put("ultima_notificacion", ahora)
        return writableDatabase.update("recordatorios", valores,
            "id = ? AND cumplido = 0 AND ((repetir = 0 AND ultima_notificacion = 0) OR (repetir = 1 AND ultima_notificacion < ?))",
            arrayOf(id.toString(), inicioDia.toString())) == 1
    }

}
