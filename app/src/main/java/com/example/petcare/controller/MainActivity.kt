package com.example.petcare.controller

import android.content.Intent
import android.os.Bundle
import android.os.Build
import android.Manifest
import android.provider.Settings
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import com.example.petcare.avisos.AvisosRecordatorios
import com.example.petcare.avisos.ProgramadorRecordatorios
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.petcare.R

class MainActivity : AppCompatActivity() {
    private val permisoAvisos = registerForActivityResult(ActivityResultContracts.RequestPermission()) {
        actualizarPermiso()
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))

        AvisosRecordatorios(this).crearCanal()
        findViewById<Button>(R.id.btnPermitirAvisos).setOnClickListener {
            if (Build.VERSION.SDK_INT >= 33 && !AvisosRecordatorios(this).permitidos() &&
                !getPreferences(MODE_PRIVATE).getBoolean("permiso_pedido", false)) {
                getPreferences(MODE_PRIVATE).edit().putBoolean("permiso_pedido", true).apply()
                permisoAvisos.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                intent.putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
                startActivity(intent)
            }
        }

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

    override fun onResume() {
        super.onResume()
        actualizarPermiso()
    }

    private fun actualizarPermiso() {
        val permitido = AvisosRecordatorios(this).permitidos()
        findViewById<TextView>(R.id.tvPermisoAvisos).setText(
            if (permitido) R.string.avisos_permitidos else R.string.avisos_bloqueados)
        findViewById<Button>(R.id.btnPermitirAvisos).visibility =
            if (permitido) android.view.View.GONE else android.view.View.VISIBLE
        Thread {
            try { ProgramadorRecordatorios(this).reprogramarTodo() }
            catch (error: Exception) { android.util.Log.e("PetCare", "No se pudieron recuperar los avisos", error) }
        }.start()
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
