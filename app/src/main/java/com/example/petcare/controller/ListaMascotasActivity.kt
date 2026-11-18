package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.model.RepositorioEjemplo
import com.example.petcare.view.MascotaAdapter

class ListaMascotasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_mascotas)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val rvMascotas = findViewById<RecyclerView>(R.id.rvListaMascotas)
        val mascotas = RepositorioEjemplo.obtenerMascotas()
        rvMascotas.layoutManager = LinearLayoutManager(this)

        val adapter = MascotaAdapter(mascotas) { mascota ->
            val intent = Intent(this, DetalleMascotaActivity::class.java)
            intent.putExtra("MASCOTA_OBJ", mascota)
            startActivity(intent)
        }
        rvMascotas.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
