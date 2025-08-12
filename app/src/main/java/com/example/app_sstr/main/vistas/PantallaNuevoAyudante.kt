package com.example.app_sstr.main.vistas

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador
import com.example.app_sstr.main.aplicacion_sstr.trabajador.presentation.TrabajadorViewModel
import com.google.android.material.textfield.TextInputEditText

class PantallaNuevoAyudante : AppCompatActivity() {
    private lateinit var salir: ImageView
    private lateinit var nombre: TextInputEditText
    private lateinit var numero: TextInputEditText
    private lateinit var especialidad: TextInputEditText
    private lateinit var agregar: AppCompatButton
    private lateinit var trabajadorViewModel: TrabajadorViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ayudantes)
        initComponents()
        initListeners()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    private fun initComponents(){
        salir = findViewById<ImageView>(R.id.img_salir)
        nombre = findViewById<TextInputEditText>(R.id.et_nombre_completo)
        numero = findViewById<TextInputEditText>(R.id.et_phone_number)
        especialidad = findViewById<TextInputEditText>(R.id.et_especialidad)
        agregar = findViewById<AppCompatButton>(R.id.btn_agregarA)
        trabajadorViewModel = ViewModelProvider(this).get(TrabajadorViewModel::class.java)
    }
    private fun initListeners(){
        salir.setOnClickListener { finish() }
        agregar.setOnClickListener {
            if(camposLlenos(nombre, numero, especialidad)){
                agregarNuevoAyudante()
            }else{
                Toast.makeText(this, "Campos incompletos", Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun agregarNuevoAyudante(){
        val nuevoTrabajador = entidadTrabajador(
            nombre.text.toString(),
            numero.text.toString(),
            especialidad.text.toString()
        )
        trabajadorViewModel.insertTrabajador(nuevoTrabajador)
        Toast.makeText(this, "Trabajador ${nombre.text.toString()} registrado", Toast.LENGTH_SHORT).show()
        finish() // si quieres cerrar la pantalla
    }

    private fun camposLlenos(vararg campos: TextInputEditText): Boolean {
        var todosLlenos = true
        for (campo in campos) {
            if (campo.text.toString().trim().isEmpty()) {
                campo.error = "Este campo es obligatorio"
                todosLlenos = false
            }
            else {
                Log.d("camposLlenos", campo.text.toString() + "esta lleno")
            }
        }
        return todosLlenos
    }
}