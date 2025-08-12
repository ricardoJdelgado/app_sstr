package com.example.app_sstr.main.vistas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.app_sstr.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.example.app_sstr.main.aplicacion_sstr.user.presentation.UsersViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var user: TextInputEditText
    private lateinit var pass: TextInputEditText
    private lateinit var boton: MaterialButton
    private lateinit var usersViewModel: UsersViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        inicializar()
        lifecycleScope.launch(Dispatchers.IO) {
            usersViewModel.prepararBD()
        }

        boton.setOnClickListener {
            if(campovacio(user)&&campovacio(pass)){
                usersViewModel.validarCredenciales(user.text.toString(), pass.text.toString()) { esValido ->
                    if (esValido) {
                        Toast.makeText(this, "Login exitoso", Toast.LENGTH_SHORT).show()
                        val intentNC = Intent(this, MenuPrinicipal::class.java)
                        startActivity(intentNC)
                        // Navegar a otra actividad o mostrar pantalla principal
                    } else {
                        Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun inicializar() {
        user=findViewById(R.id.et_user)
        pass=findViewById(R.id.et_pass)
        boton=findViewById(R.id.btn_ingresar)
        usersViewModel = ViewModelProvider(this).get(UsersViewModel::class.java)
    }
    private fun campovacio(campo:TextInputEditText):Boolean{
        if(campo.text.toString().isEmpty()){
            Toast.makeText(this, "${campo.id} vacio", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}