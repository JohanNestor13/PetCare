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

class FormMascotaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_mascota)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val etNombre = findViewById<EditText>(R.id.etNombreMascota)
        val spEspecie = findViewById<Spinner>(R.id.spEspecie)
        val etRaza = findViewById<EditText>(R.id.etRazaMascota)
        val etPeso = findViewById<EditText>(R.id.etPesoMascota)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarMascota)

        val especies = resources.getStringArray(R.array.especies)
        spEspecie.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, especies)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val raza = etRaza.text.toString().trim()
            val peso = etPeso.text.toString().trim()
            var esValido = true

            if (nombre.isEmpty()) {
                etNombre.error = getString(R.string.campo_vacio)
                esValido = false
            }
            if (raza.isEmpty()) {
                etRaza.error = getString(R.string.campo_vacio)
                esValido = false
            }
            if (peso.isEmpty()) {
                etPeso.error = getString(R.string.campo_vacio)
                esValido = false
            } else {
                val numero = peso.replace(',', '.').toDoubleOrNull()
                if (numero == null || !numero.isFinite() || numero <= 0) {
                    etPeso.error = getString(R.string.peso_invalido)
                    esValido = false
                }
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
