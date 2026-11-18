package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))

        val btnRegistro = findViewById<Button>(R.id.btnIrRegistro)
        val btnLista = findViewById<Button>(R.id.btnIrLista)
        val btnRecordatorio = findViewById<Button>(R.id.btnIrRecordatorio)

        findViewById<Button>(R.id.btnIrRecordatorios).setOnClickListener {
            startActivity(Intent(this, ListaRecordatoriosActivity::class.java))
        }

        btnRegistro.setOnClickListener {
            val intent = Intent(this, FormMascotaActivity::class.java)
            startActivity(intent)
        }

        btnLista.setOnClickListener {
            val intent = Intent(this, ListaMascotasActivity::class.java)
            startActivity(intent)
        }

        btnRecordatorio.setOnClickListener {
            val intent = Intent(this, FormRecordatorioActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.opcion_recordatorios -> {
                startActivity(Intent(this, ListaRecordatoriosActivity::class.java))
                return true
            }
            R.id.opcion_registro -> {
                val intent = Intent(this, FormMascotaActivity::class.java)
                startActivity(intent)
                return true
            }
            R.id.opcion_lista -> {
                val intent = Intent(this, ListaMascotasActivity::class.java)
                startActivity(intent)
                return true
            }
            R.id.opcion_recordatorio -> {
                val intent = Intent(this, FormRecordatorioActivity::class.java)
                startActivity(intent)
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}
