package com.example.petcare.controller

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petcare.R

class FormMascotaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_mascota)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val etNombre = findViewById<EditText>(R.id.etNombreMascota)
        val spEspecie = findViewById<Spinner>(R.id.spEspecie)
        val etRaza = findViewById<EditText>(R.id.etRazaMascota)
        val etPeso = findViewById<EditText>(R.id.etPesoMascota)
        val cbVacunado = findViewById<CheckBox>(R.id.cbVacunado)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarMascota)

        val especies = arrayOf("Perro", "Gato", "Ave", "Conejo")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, especies)
        spEspecie.adapter = adapter

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val raza = etRaza.text.toString().trim()
            val peso = etPeso.text.toString().trim()

            var esValido = true

            if (nombre.isEmpty()) {
                etNombre.error = getString(R.string.error_campo_vacio)
                esValido = false
            }
            if (raza.isEmpty()) {
                etRaza.error = getString(R.string.error_campo_vacio)
                esValido = false
            }
            if (peso.isEmpty()) {
                etPeso.error = getString(R.string.error_campo_vacio)
                esValido = false
            }

            if (esValido) {
                Toast.makeText(this, getString(R.string.msj_mascota_guardada), Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}