package com.example.petcare.controller

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petcare.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnIrRegistro = findViewById<Button>(R.id.btnIrRegistro)
        val btnIrLista = findViewById<Button>(R.id.btnIrLista)
        val btnIrRecordatorio = findViewById<Button>(R.id.btnIrRecordatorio)

        btnIrRegistro.setOnClickListener {
            Toast.makeText(this, "Navegar a Registro", Toast.LENGTH_SHORT).show()
        }

        btnIrLista.setOnClickListener {
            Toast.makeText(this, "Navegar a Lista", Toast.LENGTH_SHORT).show()
        }

        btnIrRecordatorio.setOnClickListener {
            Toast.makeText(this, "Navegar a Recordatorio", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.opcion_registro -> {
                Toast.makeText(this, "Opción Registro seleccionada", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.opcion_lista -> {
                Toast.makeText(this, "Opción Lista seleccionada", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.opcion_recordatorio -> {
                Toast.makeText(this, "Opción Recordatorio seleccionada", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}