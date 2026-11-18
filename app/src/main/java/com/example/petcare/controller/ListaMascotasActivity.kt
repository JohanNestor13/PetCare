package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.view.MascotaAdapter

class ListaMascotasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_mascotas)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        findViewById<RecyclerView>(R.id.rvListaMascotas).layoutManager = LinearLayoutManager(this)
        findViewById<Button>(R.id.btnNuevaMascota).setOnClickListener {
            startActivity(Intent(this, FormMascotaActivity::class.java))
        }
        findViewById<Button>(R.id.btnReintentar).setOnClickListener { cargarLista() }
    }

    override fun onResume() {
        super.onResume()
        cargarLista()
    }

    private fun cargarLista() {
        val lista = findViewById<RecyclerView>(R.id.rvListaMascotas)
        val estado = findViewById<TextView>(R.id.tvEstadoLista)
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        val reintentar = findViewById<Button>(R.id.btnReintentar)
        progreso.visibility = View.VISIBLE
        estado.visibility = View.VISIBLE
        estado.setText(R.string.cargando)
        lista.visibility = View.GONE
        reintentar.visibility = View.GONE
        Thread {
            try {
                val mascotas = PetCareServicio(this).listarMascotas()
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        progreso.visibility = View.GONE
                        estado.setText(R.string.sin_mascotas)
                        estado.visibility = if (mascotas.isEmpty()) View.VISIBLE else View.GONE
                        lista.visibility = View.VISIBLE
                        lista.adapter = MascotaAdapter(mascotas) { mascota ->
                            val intent = Intent(this, DetalleMascotaActivity::class.java)
                            intent.putExtra("MASCOTA_ID", mascota.id)
                            startActivity(intent)
                        }
                    }
                }
            } catch (error: android.database.sqlite.SQLiteException) {
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        progreso.visibility = View.GONE
                        estado.setText(R.string.error_bd)
                        reintentar.visibility = View.VISIBLE
                    }
                }
            }
        }.start()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
