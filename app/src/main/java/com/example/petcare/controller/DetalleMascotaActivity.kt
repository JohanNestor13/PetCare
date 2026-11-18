package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.negocio.Resultado
import com.example.petcare.view.Mensajes

class DetalleMascotaActivity : AppCompatActivity() {
    private var mascotaId = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_mascota)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        mascotaId = intent.getLongExtra("MASCOTA_ID", 0)
        findViewById<Button>(R.id.btnEditarMascota).setOnClickListener {
            val intent = Intent(this, FormMascotaActivity::class.java)
            intent.putExtra("MASCOTA_ID", mascotaId)
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnEliminarMascota).setOnClickListener {
            AlertDialog.Builder(this)
                .setMessage(R.string.confirmar_eliminar)
                .setNegativeButton(R.string.cancelar, null)
                .setPositiveButton(R.string.eliminar) { _, _ -> eliminar() }
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        val estado = findViewById<TextView>(R.id.tvEstadoDetalle)
        try {
            val mascota = PetCareServicio(this).buscarMascota(mascotaId)
            if (mascota == null) {
                Toast.makeText(this, R.string.no_encontrado, Toast.LENGTH_SHORT).show()
                finish()
                return
            }
            findViewById<TextView>(R.id.tvDetalleNombre).text = getString(R.string.nombre_detalle, mascota.nombre)
            findViewById<TextView>(R.id.tvDetalleEspecie).text = getString(R.string.especie_detalle, mascota.especie)
            findViewById<TextView>(R.id.tvDetalleRaza).text = getString(R.string.raza_detalle, mascota.raza)
            findViewById<TextView>(R.id.tvDetallePeso).text = getString(R.string.peso_detalle, mascota.peso)
            val vacunado = getString(if (mascota.vacunado) R.string.si else R.string.no)
            findViewById<TextView>(R.id.tvDetalleVacunas).text = getString(R.string.vacuna_detalle, vacunado)
            estado.text = ""
        } catch (error: android.database.sqlite.SQLiteException) {
            estado.setText(R.string.error_bd)
            findViewById<Button>(R.id.btnEditarMascota).isEnabled = false
            findViewById<Button>(R.id.btnEliminarMascota).isEnabled = false
        }
    }

    private fun eliminar() {
        val boton = findViewById<Button>(R.id.btnEliminarMascota)
        val estado = findViewById<TextView>(R.id.tvEstadoDetalle)
        boton.isEnabled = false
        estado.setText(R.string.eliminando)
        Thread {
            val resultado = PetCareServicio(this).eliminarMascota(mascotaId)
            runOnUiThread {
                if (!isFinishing && !isDestroyed) {
                    boton.isEnabled = true
                    if (resultado == Resultado.OK) {
                        Toast.makeText(this, R.string.eliminado, Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        estado.setText(Mensajes.recurso(resultado))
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
