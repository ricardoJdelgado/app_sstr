package com.example.app_sstr.main.vistas

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.app_sstr.R
import com.example.app_sstr.main.EstadosAdapter
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajosAdapter
import com.example.app_sstr.main.aplicacion_sstr.cliente.presentation.ClienteViewModel
import com.example.app_sstr.main.aplicacion_sstr.tipo.presentation.TipoViewModel
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajoViewModel

class PantallaBuscarTrabajo : AppCompatActivity() {

    //private lateinit var rvEstados: RecyclerView

    //private lateinit var rvtrabajos: RecyclerView
    private lateinit var estadosAdapter: EstadosAdapter

    private lateinit var salir: ImageView
    private lateinit var nombre: EditText
    private lateinit var apellido: EditText
    private lateinit var buscar: AppCompatButton
    private lateinit var rv_listaTrabajos: RecyclerView
    private lateinit var clienteViewModel: ClienteViewModel
    private lateinit var trabajoViewModel: TrabajoViewModel
    private lateinit var trabajosAdapter: TrabajosAdapter

    private lateinit var tipoViewModel: TipoViewModel

    private lateinit var tipoMap: Map<Int, String>

    /*private val estados = listOf(
        EstadosCategorias.PendientePrueba,
        EstadosCategorias.EnTrabajo,
        EstadosCategorias.Terminado
    )*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_buscar_trabajo)
        initComponents()
        initListeners()

        tipoViewModel.tipos.observe(this) { tipos ->
            tipoMap = tipos.associateBy({ it.id_tipo }, { it.prenda })
        }

        //initUI()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initComponents() {
        /*rvEstados = findViewById<RecyclerView>(R.id.rvEstados)
        rvtrabajos = findViewById<RecyclerView>(R.id.rvEstados)*/
        salir = findViewById<ImageView>(R.id.close_button)
        nombre = findViewById<EditText>(R.id.etNombre)
        apellido = findViewById<EditText>(R.id.etApellido)
        buscar = findViewById<AppCompatButton>(R.id.btnBuscar)
        rv_listaTrabajos = findViewById<RecyclerView>(R.id.rvTrabajos)
        clienteViewModel =  ViewModelProvider(this).get(ClienteViewModel::class.java)
        trabajoViewModel = ViewModelProvider(this).get(TrabajoViewModel::class.java)
        trabajosAdapter = TrabajosAdapter(emptyList()) { trabajo ->
            trabajo.estado = "Terminado"
            trabajoViewModel.actualizarTrabajo(trabajo)
            Toast.makeText(this, "Trabajo marcado como Terminado", Toast.LENGTH_SHORT).show()
            // Opcional: Actualiza el botón o la lista
            buscarCliente() // Vuelve a cargar la lista para reflejar el cambio
        }
        rv_listaTrabajos.layoutManager = LinearLayoutManager(this)
        rv_listaTrabajos.adapter = trabajosAdapter
        tipoViewModel = ViewModelProvider(this).get(TipoViewModel::class.java)
    }

    private fun initListeners(){
        buscar.setOnClickListener {
            buscarCliente()
        }

        salir.setOnClickListener { finish() }

    }

    private fun buscarCliente(){
        clienteViewModel.getClientePorNombreYApellido(nombre.text.toString(), apellido.text.toString()).observeOnce(this@PantallaBuscarTrabajo){idCliente ->
            if (idCliente!=null){
                Log.d("BuscarTrabajo", "Cliente EXISTE con ID $idCliente" + idCliente.toString())
                //Toast.makeText(this, "el cliente existe con ID -> ${idCliente.id_cliente}", Toast.LENGTH_SHORT).show()
                buscarTrabajos(idCliente.id_cliente)
                return@observeOnce
            }else{
                Log.d("Insert", "Cliente NO existe, se insertará uno nuevo")
                // Esperar y volver a buscar el cliente recién insertado

            }
        }

    }

    private fun buscarTrabajos(IDcliente: Int){
        trabajoViewModel.getTrabajosActivosPorCliente(IDcliente).observe(this) { trabajos ->
            if (!trabajos.isNullOrEmpty()) {
                val ids = trabajos.map { it.id_trabajo }
                trabajosAdapter.setListaTrabajos(trabajos, tipoMap)
                Log.d("BuscarTrabajo", "-- IDs de trabajos activos: $ids")
                //Toast.makeText(this, "-- IDs de trabajos activos: $ids", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No hay trabajos pendientes", Toast.LENGTH_SHORT).show()
                trabajosAdapter.setListaTrabajos(emptyList(), tipoMap)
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
    /*private  fun initUI(){
        estadosAdapter = EstadosAdapter(estados)
        rvEstados.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvEstados.adapter = estadosAdapter
    }*/
}