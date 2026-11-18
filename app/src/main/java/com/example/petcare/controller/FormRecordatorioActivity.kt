package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.model.Mascota
import com.example.petcare.model.Recordatorio
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.negocio.Resultado
import com.example.petcare.view.Mensajes

class FormRecordatorioActivity : AppCompatActivity() {
    private val mascotas = ArrayList<Mascota>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_recordatorio)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val servicio = PetCareServicio(this)
        val id = intent.getLongExtra("RECORDATORIO_ID", 0)
        val selector = findViewById<Spinner>(R.id.spMascota)
        val descripcion = findViewById<EditText>(R.id.etDescripcionRecordatorio)
        val hora = findViewById<EditText>(R.id.etHoraRecordatorio)
        val repetir = findViewById<CheckBox>(R.id.cbRepetir)
        val cumplido = findViewById<CheckBox>(R.id.cbCumplido)
        val guardar = findViewById<Button>(R.id.btnGuardarRecordatorio)
        val eliminar = findViewById<Button>(R.id.btnEliminarRecordatorio)
        val crearMascota = findViewById<Button>(R.id.btnCrearPrimeraMascota)
        val estado = findViewById<TextView>(R.id.tvEstadoFormulario)
        guardar.isEnabled = false
        estado.setText(R.string.cargando)
        if (id > 0) supportActionBar?.setTitle(R.string.editar_recordatorio)

        crearMascota.setOnClickListener {
            startActivity(Intent(this, FormMascotaActivity::class.java))
            finish()
        }

        Thread {
            try {
                val datos = servicio.listarMascotas()
                val recordatorio = if (id > 0) servicio.buscarRecordatorio(id) else null
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        mascotas.addAll(datos)
                        val nombres = ArrayList<String>()
                        for (mascota in mascotas) nombres.add(mascota.nombre)
                        selector.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)
                        estado.text = ""
                        guardar.isEnabled = mascotas.isNotEmpty()
                        if (mascotas.isEmpty()) {
                            estado.setText(R.string.mascota_requerida)
                            crearMascota.visibility = View.VISIBLE
                        }
                        if (id > 0 && recordatorio == null) {
                            estado.setText(R.string.no_encontrado)
                            guardar.isEnabled = false
                        }
                        if (recordatorio != null) {
                            eliminar.visibility = View.VISIBLE
                            if (savedInstanceState == null) {
                                selector.setSelection(mascotas.indexOfFirst { it.id == recordatorio.mascotaId }.coerceAtLeast(0))
                                descripcion.setText(recordatorio.descripcion)
                                hora.setText(recordatorio.hora)
                                repetir.isChecked = recordatorio.repetir
                                cumplido.isChecked = recordatorio.cumplido
                            }
                        }
                    }
                }
            } catch (error: android.database.sqlite.SQLiteException) {
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) estado.setText(R.string.error_bd)
                }
            }
        }.start()

        guardar.setOnClickListener {
            val posicion = selector.selectedItemPosition
            val mascotaId = mascotas.getOrNull(posicion)?.id ?: 0
            val recordatorio = Recordatorio(mascotaId, descripcion.text.toString(), hora.text.toString(),
                repetir.isChecked, cumplido.isChecked, id)
            guardar.isEnabled = false
            estado.setText(R.string.guardando)
            Thread {
                val resultado = servicio.guardarRecordatorio(recordatorio)
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        guardar.isEnabled = true
                        estado.setText(Mensajes.recurso(resultado))
                        if (resultado == Resultado.OK) {
                            Toast.makeText(this, R.string.guardado, Toast.LENGTH_SHORT).show()
                            finish()
                        }
                    }
                }
            }.start()
        }

        eliminar.setOnClickListener {
            AlertDialog.Builder(this)
                .setMessage(R.string.confirmar_eliminar)
                .setNegativeButton(R.string.cancelar, null)
                .setPositiveButton(R.string.eliminar) { _, _ ->
                    eliminar.isEnabled = false
                    guardar.isEnabled = false
                    estado.setText(R.string.eliminando)
                    Thread {
                        val resultado = servicio.eliminarRecordatorio(id)
                        runOnUiThread {
                            if (!isFinishing && !isDestroyed) {
                                eliminar.isEnabled = true
                                guardar.isEnabled = true
                                if (resultado == Resultado.OK) {
                                    Toast.makeText(this, R.string.eliminado, Toast.LENGTH_SHORT).show()
                                    finish()
                                } else estado.setText(Mensajes.recurso(resultado))
                            }
                        }
                    }.start()
                }.show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
