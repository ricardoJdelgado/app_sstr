package com.example.app_sstr.main.vistas

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.AppDatabase
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajoViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MenuPrinicipal : AppCompatActivity() {

    private lateinit var cv_NuevoCliente:CardView
    private lateinit var cv_BuscarCliente:CardView
    private lateinit var cv_Trabajos:CardView
    private lateinit var cv_Ayudantes:CardView
    private lateinit var cv_Reportes:CardView
    private lateinit var cv_AsginarAyudante: CardView
    private lateinit var cv_exit:CardView
    private lateinit var db: AppDatabase
    private lateinit var trabajoViewModel: TrabajoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_prinicipal)
        //AppDatabase.getDatabase(this)
        initComponents()
        initListeners()

        actulizarBDalosEntregado()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        /*val menuPrincipal = findViewById<TextView>(R.id.menuPrincipal)
        val name: String = intent.extras?.getString("EXTRA_NAME").orEmpty()
        menuPrincipal.text = "Hola $name"*/
    }

    private fun initComponents() {
        cv_NuevoCliente = findViewById(R.id.cv_NuevoCliente)
        cv_Trabajos = findViewById(R.id.cv_BuscarTrabajo)
        cv_Ayudantes = findViewById(R.id.cv_Ayudantes)
        cv_Reportes = findViewById(R.id.cv_Reportes)
        cv_exit = findViewById(R.id.cv_exit)
        cv_BuscarCliente = findViewById(R.id.cv_BuscatCliente)
        cv_AsginarAyudante = findViewById(R.id.cv_AsignarAyudante)
        db = AppDatabase.getInstance(this)
        trabajoViewModel = ViewModelProvider(this).get(TrabajoViewModel::class.java)
    }

    private fun initListeners() {
        cv_NuevoCliente.setOnClickListener{
            val intentNC = Intent(this, PantallaNuevoCliente::class.java)
            startActivity(intentNC)
        }
        cv_BuscarCliente.setOnClickListener{
            val intentBC = Intent(this, PantallaBuscarCliente::class.java)
            startActivity(intentBC)
        }
        cv_Trabajos.setOnClickListener{
            val intentT = Intent(this, PantallaBuscarTrabajo::class.java)
            startActivity(intentT)
        }
        cv_Ayudantes.setOnClickListener{
            val intentA = Intent(this, PantallaNuevoAyudante::class.java)
            startActivity(intentA)
        }
        cv_Reportes.setOnClickListener{
            val intentR = Intent(this, PantallaMenuReportes::class.java)
            startActivity(intentR)
        }
        cv_AsginarAyudante.setOnClickListener {
            val intentAA = Intent(this, PantallaAsignartrabajo::class.java)
            startActivity(intentAA)
        }
        cv_exit.setOnClickListener(){
            finish()
        }
    }

    private fun actulizarBDalosEntregado(){
        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val fechaHoy = formato.format(Date())
        trabajoViewModel.actualizarTrabajosEntregados(fechaHoy)
    }


}