package com.example.petcare.controller

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.model.Mascota
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.negocio.Resultado
import com.example.petcare.view.Mensajes

class FormMascotaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_mascota)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val servicio = PetCareServicio(this)
        val id = intent.getLongExtra("MASCOTA_ID", 0)
        val nombre = findViewById<EditText>(R.id.etNombreMascota)
        val especie = findViewById<Spinner>(R.id.spEspecie)
        val raza = findViewById<EditText>(R.id.etRazaMascota)
        val peso = findViewById<EditText>(R.id.etPesoMascota)
        val vacunado = findViewById<CheckBox>(R.id.cbVacunado)
        val guardar = findViewById<Button>(R.id.btnGuardarMascota)
        val estado = findViewById<TextView>(R.id.tvEstadoFormulario)
        val especies = resources.getStringArray(R.array.especies)
        especie.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, especies)

        if (id > 0) {
            supportActionBar?.setTitle(R.string.editar_mascota)
            try {
                val mascota = servicio.buscarMascota(id)
                if (mascota == null) {
                    estado.setText(R.string.no_encontrado)
                    guardar.isEnabled = false
                } else if (savedInstanceState == null) {
                    nombre.setText(mascota.nombre)
                    especie.setSelection(especies.indexOf(mascota.especie).coerceAtLeast(0))
                    raza.setText(mascota.raza)
                    peso.setText(mascota.peso.toString())
                    vacunado.isChecked = mascota.vacunado
                }
            } catch (error: android.database.sqlite.SQLiteException) {
                estado.setText(R.string.error_bd)
                guardar.isEnabled = false
            }
        }

        guardar.setOnClickListener {
            val numero = peso.text.toString().trim().replace(',', '.').toDoubleOrNull() ?: Double.NaN
            val mascota = Mascota(nombre.text.toString(), especie.selectedItem.toString(),
                raza.text.toString(), numero, vacunado.isChecked, id)
            guardar.isEnabled = false
            estado.setText(R.string.guardando)
            Thread {
                val resultado = servicio.guardarMascota(mascota)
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
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
