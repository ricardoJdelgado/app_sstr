package com.example.app_sstr.main.vistas

import android.os.Bundle
import android.widget.ImageView
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajoViewModel

class PantallaMostrarReporte : AppCompatActivity() {
    private lateinit var tabla: TableLayout
    private lateinit var salir: ImageView

    private lateinit var trabajoViewModel: TrabajoViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_mostrar_reporte)
        initComponents()
        initListeners()
        val reporteMostrar = intent.getIntExtra("Reporte", -1)
        when (reporteMostrar){
            1 -> {
                mostrarTrabajosPendientes()
            }
            2 -> {
                mostrarIngresosPorAdelantos()
            }
            3 -> {
                mostrarEntregasProximas()
            }
            4 -> {
                mostrarTerminados()
            }
            5 -> {
                mostrarEntregados()
            }
            else -> {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun initComponents(){
        tabla = findViewById<TableLayout>(R.id.tabla)
        trabajoViewModel = ViewModelProvider(this).get(TrabajoViewModel::class.java)
        salir = findViewById<ImageView>(R.id.img_salir)
    }
    private fun initListeners(){
        salir.setOnClickListener { finish() }
    }


    private fun mostrarEntregados(){
        trabajoViewModel.obtenerTrabajosEntregadosconInfo().observe(this){ lista ->
            tabla.removeAllViews()

            val filaEncabezado = TableRow(this).apply {
                setBackgroundColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.Sstr4))
            }
            val columnas = listOf("Cliente", "Prenda", "Estado", "Precio")
            columnas.forEach { titulo ->
                val textView = TextView(this).apply {
                    text = titulo
                    setTextColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.white))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 16f
                }
                filaEncabezado.addView(textView)
            }
            tabla.addView(filaEncabezado)

            lista.forEachIndexed { index, trabajo ->
                val fila = TableRow(this)

                // Alternar colores por fila
                val bgColor = if (index % 2 == 0)
                    ContextCompat.getColor(this, R.color.white)
                else
                    ContextCompat.getColor(this, R.color.Sstr2)

                fila.setBackgroundColor(bgColor)

                val tvCliente = TextView(this).apply {
                    text = "${trabajo.cliente.nombres} ${trabajo.cliente.apellidos}"
                    setPadding(4, 4, 4, 4)
                }

                val tvPrenda = TextView(this).apply {
                    text = trabajo.tipo.prenda
                    setPadding(4, 4, 4, 4)
                }

                val tvEstado = TextView(this).apply {
                    text = trabajo.trabajo.estado
                    setPadding(4, 4, 4, 4)
                }

                val tvPrecio = TextView(this).apply {
                    text = trabajo.tipo.precio.toString()
                    setPadding(4,4,4,4)
                }

                fila.addView(tvCliente)
                fila.addView(tvPrenda)
                fila.addView(tvEstado)
                fila.addView(tvPrecio)

                tabla.addView(fila)
            }
        }
    }
    private fun mostrarTerminados(){
        trabajoViewModel.obtenerTrabajosTerminadosconInfo().observe(this){ lista ->
            tabla.removeAllViews()

            val filaEncabezado = TableRow(this).apply {
                setBackgroundColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.Sstr4))
            }
            val columnas = listOf("Cliente", "Prenda", "Estado", "Fecha de Entrega")
            columnas.forEach { titulo ->
                val textView = TextView(this).apply {
                    text = titulo
                    setTextColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.white))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 16f
                }
                filaEncabezado.addView(textView)
            }
            tabla.addView(filaEncabezado)

            lista.forEachIndexed { index, trabajo ->
                val fila = TableRow(this)

                // Alternar colores por fila
                val bgColor = if (index % 2 == 0)
                    ContextCompat.getColor(this, R.color.white)
                else
                    ContextCompat.getColor(this, R.color.Sstr2)

                fila.setBackgroundColor(bgColor)

                val tvCliente = TextView(this).apply {
                    text = "${trabajo.cliente.nombres} ${trabajo.cliente.apellidos}"
                    setPadding(4, 4, 4, 4)
                }

                val tvPrenda = TextView(this).apply {
                    text = trabajo.tipo.prenda
                    setPadding(4, 4, 4, 4)
                }

                val tvEstado = TextView(this).apply {
                    text = trabajo.trabajo.estado
                    setPadding(4, 4, 4, 4)
                }

                val tvFecha = TextView(this).apply {
                    text = trabajo.trabajo.fechaentrega
                    setPadding(4,4,4,4)
                }

                fila.addView(tvCliente)
                fila.addView(tvPrenda)
                fila.addView(tvEstado)
                fila.addView(tvFecha)

                tabla.addView(fila)
            }
        }
    }
    private fun mostrarEntregasProximas(){
        trabajoViewModel.getTrabajosPendientesDePrueba().observe(this){ lista ->
            tabla.removeAllViews()

            val filaEncabezado = TableRow(this).apply {
                setBackgroundColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.Sstr4))
            }

            val columnas = listOf("Cliente", "Prenda", "Contacto", "Fecha de Entrega")
            columnas.forEach { titulo ->
                val textView = TextView(this).apply {
                    text = titulo
                    setTextColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.white))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 16f
                }
                filaEncabezado.addView(textView)
            }

            tabla.addView(filaEncabezado)

            // ORDENAR por fecha más próxima a la actual
            val formato = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
            val listaOrdenada = lista.sortedBy { trabajo ->
                try {
                    formato.parse(trabajo.trabajo.fechaentrega)
                } catch (e: Exception) {
                    null // si falla el parseo, lo pone al final
                }
            }

            //aqui listamos los datos
            lista.forEachIndexed { index, trabajo ->
                val fila = TableRow(this)

                // Alternar colores por fila
                val bgColor = if (index % 2 == 0)
                    ContextCompat.getColor(this, R.color.white)
                else
                    ContextCompat.getColor(this, R.color.Sstr2)

                fila.setBackgroundColor(bgColor)

                val tvCliente = TextView(this).apply {
                    text = "${trabajo.cliente.nombres} ${trabajo.cliente.apellidos}"
                    setPadding(4, 4, 4, 4)
                }

                val tvPrenda = TextView(this).apply {
                    text = trabajo.tipo.prenda
                    setPadding(4, 4, 4, 4)
                }

                val tvTelefono = TextView(this).apply {
                    text = trabajo.cliente.telefono
                    setPadding(4, 4, 4, 4)
                }

                val tvFecha = TextView(this).apply {
                    text = trabajo.trabajo.fechaentrega
                    setPadding(4,4,4,4)
                }

                fila.addView(tvCliente)
                fila.addView(tvPrenda)
                fila.addView(tvTelefono)
                fila.addView(tvFecha)

                tabla.addView(fila)
            }
        }
    }

    private fun mostrarIngresosPorAdelantos(){
        trabajoViewModel.getTrabajosPendientesDePrueba().observe(this){ lista ->
            tabla.removeAllViews()

            val filaEncabezado = TableRow(this).apply {
                setBackgroundColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.Sstr4))
            }

            val columnas = listOf("Cliente", "Prenda", "Adelanto", "Fecha de Registro")
            columnas.forEach { titulo ->
                val textView = TextView(this).apply {
                    text = titulo
                    setTextColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.white))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 16f
                }
                filaEncabezado.addView(textView)
            }
            tabla.addView(filaEncabezado)
            //aqui listamos los datos
            lista.forEachIndexed { index, trabajo ->
                val fila = TableRow(this)

                val bgColor = if (index % 2 == 0)
                    ContextCompat.getColor(this, R.color.white)
                else
                    ContextCompat.getColor(this, R.color.Sstr2)

                fila.setBackgroundColor(bgColor)

                val tvCliente = TextView(this).apply {
                    text = "${trabajo.cliente.nombres} ${trabajo.cliente.apellidos}"
                    setPadding(4, 4, 4, 4)
                }

                val tvPrenda = TextView(this).apply {
                    text = trabajo.tipo.prenda
                    setPadding(4, 4, 4, 4)
                }

                val tvAdelanto = TextView(this).apply {
                    text = trabajo.trabajo.adelanto.toString()
                    setPadding(4, 4, 4, 4)
                }

                val tvFecha = TextView(this).apply {
                    text = trabajo.trabajo.fecharegistro
                    setPadding(4,4,4,4)
                }

                fila.addView(tvCliente)
                fila.addView(tvPrenda)
                fila.addView(tvAdelanto)
                fila.addView(tvFecha)

                tabla.addView(fila)
            }
        }
    }

    private fun mostrarTrabajosPendientes(){
        trabajoViewModel.getTrabajosPendientesDePrueba().observe(this){ lista ->
            /*while (tabla.childCount > 1) {
                tabla.removeViewAt(1)
            }*/
            tabla.removeAllViews()

            val filaEncabezado = TableRow(this).apply {
                setBackgroundColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.Sstr4))
            }

            val columnas = listOf("Cliente", "Prenda", "Estado", "Fecha Prueba")
            columnas.forEach { titulo ->
                val textView = TextView(this).apply {
                    text = titulo
                    //setPadding(16, 12, 16, 12)
                    setTextColor(ContextCompat.getColor(this@PantallaMostrarReporte, R.color.white))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 16f
                }
                filaEncabezado.addView(textView)
            }

            tabla.addView(filaEncabezado)

            //aqui listamos los datos
            lista.forEachIndexed { index, trabajo ->
                val fila = TableRow(this)

                // Alternar colores por fila
                val bgColor = if (index % 2 == 0)
                    ContextCompat.getColor(this, R.color.white)
                else
                    ContextCompat.getColor(this, R.color.Sstr2)

                fila.setBackgroundColor(bgColor)

                val tvCliente = TextView(this).apply {
                    text = "${trabajo.cliente.nombres} ${trabajo.cliente.apellidos}"
                    setPadding(4, 4, 4, 4)
                }

                val tvPrenda = TextView(this).apply {
                    text = trabajo.tipo.prenda
                    setPadding(4, 4, 4, 4)
                }

                val tvEstado = TextView(this).apply {
                    text = trabajo.trabajo.estado
                    setPadding(4, 4, 4, 4)
                }

                val tvFecha = TextView(this).apply {
                    text = trabajo.trabajo.fechaprueba
                    setPadding(4,4,4,4)
                }

                fila.addView(tvCliente)
                fila.addView(tvPrenda)
                fila.addView(tvEstado)
                fila.addView(tvFecha)

                tabla.addView(fila)
            }
        }
    }
}