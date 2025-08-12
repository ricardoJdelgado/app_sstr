package com.example.app_sstr.main.vistas

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.cliente.presentation.ClienteViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class PantallaBuscarCliente : AppCompatActivity() {
    private lateinit var nombre: TextInputEditText
    private lateinit var apellidos: TextInputEditText
    private lateinit var cliente: TextView
    private lateinit var buscar: MaterialButton
    private lateinit var nuevoTrabajo: MaterialButton
    private lateinit var salir: ImageView

    private lateinit var clienteViewModel: ClienteViewModel

    private  var idCLiente:Int =0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_buscar_cliente)
        initComponents()
        initListeners()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initListeners(){
        buscar.setOnClickListener{
            if (camposLlenos(nombre, apellidos)){
                buscarCliente()
            }else{
                Toast.makeText(this, "Campos incompletos", Toast.LENGTH_SHORT).show()
            }
        }
        nuevoTrabajo.setOnClickListener{
            val intent = Intent(this, PantallaNuevoCliente::class.java)
            intent.putExtra("idCliente", idCLiente)
            startActivity(intent)
        }
        salir.setOnClickListener(){
            finish()
        }
    }
    private fun initComponents(){
        nombre = findViewById<TextInputEditText>(R.id.et_client_name)
        apellidos = findViewById<TextInputEditText>(R.id.et_client_apellido)
        cliente = findViewById<TextView>(R.id.tv_resultado_cliente)
        buscar = findViewById<MaterialButton>(R.id.btn_buscar_cliente)
        nuevoTrabajo = findViewById<MaterialButton>(R.id.btn_nuevo_trabajo)
        salir=findViewById(R.id.close_button)
        clienteViewModel = ViewModelProvider(this).get(ClienteViewModel::class.java)
    }

    private fun buscarCliente(){
        clienteViewModel.getClientePorNombreYApellido(nombre.text.toString(), apellidos.text.toString()).observeOnce(this@PantallaBuscarCliente){ Cliente ->
            if (Cliente!=null){
                Log.d("Buscar", "Cliente EXISTE con ID ${Cliente.id_cliente}" + Cliente.toString())
                cliente.setText("El cliente ${Cliente.nombres} --> existe")
                cliente.visibility = View.VISIBLE
                nuevoTrabajo.visibility = View.VISIBLE
                idCLiente = Cliente.id_cliente

            }else{
                Log.d("Buscar", "Cliente NO existe")
                cliente.setText("El cliente NO existe")
                cliente.visibility = View.VISIBLE
                nuevoTrabajo.visibility = View.GONE
            }
        }
    }
    fun <T> LiveData<T>.observeOnce(owner: LifecycleOwner, observer: (T) -> Unit) {
        observe(owner, object : Observer<T> {
            override fun onChanged(t: T) {
                observer(t)
                removeObserver(this)
            }
        })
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