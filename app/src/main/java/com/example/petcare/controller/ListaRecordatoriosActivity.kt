package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.negocio.PetCareServicio
import com.example.petcare.negocio.Resultado
import com.example.petcare.view.Mensajes
import com.example.petcare.view.RecordatorioAdapter

class ListaRecordatoriosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_recordatorios)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        findViewById<RecyclerView>(R.id.rvRecordatorios).layoutManager = LinearLayoutManager(this)
        findViewById<Button>(R.id.btnNuevoRecordatorio).setOnClickListener {
            startActivity(Intent(this, FormRecordatorioActivity::class.java))
        }
        findViewById<Button>(R.id.btnReintentar).setOnClickListener { cargarLista() }
    }

    override fun onResume() {
        super.onResume()
        cargarLista()
    }

    private fun cargarLista() {
        val lista = findViewById<RecyclerView>(R.id.rvRecordatorios)
        val estado = findViewById<TextView>(R.id.tvEstadoLista)
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        val reintentar = findViewById<Button>(R.id.btnReintentar)
        estado.setText(R.string.cargando)
        estado.visibility = View.VISIBLE
        progreso.visibility = View.VISIBLE
        reintentar.visibility = View.GONE
        lista.visibility = View.GONE
        Thread {
            try {
                val datos = PetCareServicio(this).listarRecordatorios()
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        progreso.visibility = View.GONE
                        estado.setText(R.string.sin_recordatorios)
                        estado.visibility = if (datos.isEmpty()) View.VISIBLE else View.GONE
                        lista.visibility = View.VISIBLE
                        lista.adapter = RecordatorioAdapter(datos, { recordatorio ->
                            val intent = Intent(this, FormRecordatorioActivity::class.java)
                            intent.putExtra("RECORDATORIO_ID", recordatorio.id)
                            startActivity(intent)
                        }, { recordatorio ->
                            AlertDialog.Builder(this)
                                .setMessage(R.string.confirmar_eliminar)
                                .setNegativeButton(R.string.cancelar, null)
                                .setPositiveButton(R.string.eliminar) { _, _ -> eliminar(recordatorio.id) }
                                .show()
                        })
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

    private fun eliminar(id: Long) {
        Thread {
            val resultado = PetCareServicio(this).eliminarRecordatorio(id)
            runOnUiThread {
                if (!isFinishing && !isDestroyed) {
                    if (resultado == Resultado.OK) cargarLista()
                    else findViewById<TextView>(R.id.tvEstadoLista).apply {
                        visibility = View.VISIBLE
                        setText(Mensajes.recurso(resultado))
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
