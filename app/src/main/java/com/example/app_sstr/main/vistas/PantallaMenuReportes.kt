package com.example.app_sstr.main.vistas

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.app_sstr.R

class PantallaMenuReportes : AppCompatActivity() {
    private  lateinit var tp: AppCompatButton //tp = Trabajos pendientes
    private  lateinit var ipa: AppCompatButton // ipa = Ingresos por adelantos
    private  lateinit var ep: AppCompatButton // ep = Entregas Proximas
    private lateinit var  termin: AppCompatButton // termin = terminados
    private lateinit var entreg: AppCompatButton // entreg = entregados
    private lateinit var salir : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_menu_reportes)
        initComponents()
        initListeners()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun initComponents(){
        tp = findViewById<AppCompatButton>(R.id.btnTrabajosPendientes)
        ipa = findViewById<AppCompatButton>(R.id.btnReporteAdelantos)
        ep = findViewById<AppCompatButton>(R.id.btnReporteEntregas)
        termin = findViewById<AppCompatButton>(R.id.btnReporteTerminados)
        entreg = findViewById<AppCompatButton>(R.id.btnReporteEntregados)
        salir = findViewById<ImageView>(R.id.img_salir)
    }
    private fun initListeners(){
        tp.setOnClickListener {
            val intentTP = Intent(this, PantallaMostrarReporte::class.java)
            intentTP.putExtra("Reporte", 1)
            startActivity(intentTP)
        }

        ipa.setOnClickListener {
            val intentIPA = Intent(this, PantallaMostrarReporte::class.java)
            intentIPA.putExtra("Reporte", 2)
            startActivity(intentIPA)
        }

        ep.setOnClickListener {
            val intentEP = Intent(this, PantallaMostrarReporte::class.java)
            intentEP.putExtra("Reporte", 3)
            startActivity(intentEP)
        }

        termin.setOnClickListener {
            val intentTermin = Intent(this, PantallaMostrarReporte::class.java)
            intentTermin.putExtra("Reporte", 4)
            startActivity(intentTermin)
        }
        entreg.setOnClickListener {
            val intentEntreg = Intent(this, PantallaMostrarReporte::class.java)
            intentEntreg.putExtra("Reporte", 5)
            startActivity(intentEntreg)
        }

        salir.setOnClickListener { finish() }
    }
}