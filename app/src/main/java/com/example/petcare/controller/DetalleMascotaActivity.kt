package com.example.petcare.controller

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.model.Mascota

class DetalleMascotaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_mascota)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val mascota: Mascota?
        if (Build.VERSION.SDK_INT >= 33) {
            mascota = intent.getSerializableExtra("MASCOTA_OBJ", Mascota::class.java)
        } else {
            @Suppress("DEPRECATION")
            mascota = intent.getSerializableExtra("MASCOTA_OBJ") as? Mascota
        }

        if (mascota == null) {
            Toast.makeText(this, R.string.sin_mascota, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val tvNombre = findViewById<TextView>(R.id.tvDetalleNombre)
        val tvEspecie = findViewById<TextView>(R.id.tvDetalleEspecie)
        val tvRaza = findViewById<TextView>(R.id.tvDetalleRaza)
        val tvPeso = findViewById<TextView>(R.id.tvDetallePeso)
        val tvVacunas = findViewById<TextView>(R.id.tvDetalleVacunas)

        var vacunado = getString(R.string.no)
        if (mascota.vacunado) {
            vacunado = getString(R.string.si)
        }

        tvNombre.text = getString(R.string.nombre_detalle, mascota.nombre)
        tvEspecie.text = getString(R.string.especie_detalle, mascota.especie)
        tvRaza.text = getString(R.string.raza_detalle, mascota.raza)
        tvPeso.text = getString(R.string.peso_detalle, mascota.peso)
        tvVacunas.text = getString(R.string.vacuna_detalle, vacunado)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
