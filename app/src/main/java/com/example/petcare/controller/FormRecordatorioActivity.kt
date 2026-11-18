package com.example.petcare.controller

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.model.RepositorioEjemplo

class FormRecordatorioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_recordatorio)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val spMascota = findViewById<Spinner>(R.id.spMascota)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcionRecordatorio)
        val etHora = findViewById<EditText>(R.id.etHoraRecordatorio)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarRecordatorio)

        val mascotas = RepositorioEjemplo.obtenerMascotas()
        val nombres = ArrayList<String>()
        for (mascota in mascotas) {
            nombres.add(mascota.nombre)
        }
        spMascota.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)

        btnGuardar.setOnClickListener {
            val descripcion = etDescripcion.text.toString().trim()
            val hora = etHora.text.toString().trim()
            var esValido = true

            if (descripcion.isEmpty()) {
                etDescripcion.error = getString(R.string.campo_vacio)
                esValido = false
            }
            if (hora.isEmpty()) {
                etHora.error = getString(R.string.campo_vacio)
                esValido = false
            }

            if (esValido) {
                Toast.makeText(this, R.string.formulario_valido, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
