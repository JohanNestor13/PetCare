package com.example.petcare.controller

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.model.DatabaseHelper
import com.example.petcare.view.MascotaAdapter

class ListaMascotasActivity : AppCompatActivity() {

    private lateinit var bd: DatabaseHelper
    private lateinit var rv: RecyclerView
    private lateinit var tvVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_mascotas)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        bd = DatabaseHelper(this)
        rv = findViewById(R.id.rvListaMascotas)
        tvVacio = findViewById(R.id.tvSinDatos)
        rv.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        cargarLista()
    }

    private fun cargarLista() {
        val datos = bd.listarMascotas()
        if (datos.isEmpty()) {
            tvVacio.visibility = View.VISIBLE
            rv.visibility = View.GONE
        } else {
            tvVacio.visibility = View.GONE
            rv.visibility = View.VISIBLE
            rv.adapter = MascotaAdapter(datos)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}