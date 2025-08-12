package com.example.app_sstr.main.vistas

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.app_sstr.R
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente
import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo
import com.example.app_sstr.main.aplicacion_sstr.cliente.presentation.ClienteViewModel
import com.example.app_sstr.main.aplicacion_sstr.tipo.presentation.TipoViewModel
import com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation.TrabajoViewModel
import com.example.app_sstr.main.aplicacion_sstr.user.presentation.UsersViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class PantallaNuevoCliente : AppCompatActivity() {

    private lateinit var nombre: TextInputEditText
    private lateinit var apellido: TextInputEditText
    private lateinit var tamaño: MaterialAutoCompleteTextView
    private lateinit var prenda: MaterialAutoCompleteTextView
    private lateinit var medida: TextInputEditText
    private lateinit var articulo: MaterialAutoCompleteTextView
    private lateinit var cod_color: TextInputEditText
    private lateinit var detalle: TextInputEditText
    private lateinit var fechaEntrega:TextInputEditText
    private lateinit var fechaPrueba:TextInputEditText
    private lateinit var costo: TextInputEditText
    private lateinit var adelanto: TextInputEditText
    private lateinit var telefono: TextInputEditText
    private lateinit var salir:ImageView
    private lateinit var btn_registrar: MaterialButton

    private lateinit var tipoViewModel: TipoViewModel
    private lateinit var clienteViewModel: ClienteViewModel
    private lateinit var trabajoViewModel: TrabajoViewModel
    private lateinit var usersViewModel: UsersViewModel

    private var clienteBuscado: Int = 0
    private var tipoPrecio: String = ""
    private var tipoId: Int = 0
    private var existeID: Int = 0
    private var IDcli:Int=0

    private val opcS1 = listOf("Hombre","Mujer","Niño")
    private val opcS2 = listOf("810003","810001","810002")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        clienteBuscado = intent.getIntExtra("idCliente",-1)
        setContentView(R.layout.activity_pantalla_nuevo_cliente)
        initComponents()
        initListeners()
        buscarPorID()
        //solo para ver los tipos
        tipoViewModel.tipos.observe(
            this
        ) { tipos: List<entidadTipo> ->
            for (tipo in tipos) {
                Log.d("TIPO", tipo.prenda)
            }
        }
        tipoViewModel.tipos.observe(this) { tipos ->
            val listaPrendas:List<String> = tipos.map { it.prenda }
        cargarComponentes(prenda, listaPrendas)
        }
        cargarComponentes(tamaño,opcS1)
        cargarComponentes(articulo,opcS2)

        //esperamos la interaccion con fecha para desplegar el ViewDate
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    //inicializo los componentes declarados(Edit Text, spinner o botones) en late init
    //sino no podre utilizarlos para nada
    private fun initComponents() {
        nombre = findViewById<TextInputEditText>(R.id.et_client_name)
        apellido = findViewById<TextInputEditText>(R.id.et_client_apellido)
        tamaño = findViewById<MaterialAutoCompleteTextView>(R.id.spn_tamaño)
        prenda = findViewById<MaterialAutoCompleteTextView>(R.id.spn_type)
        medida = findViewById<TextInputEditText>(R.id.et_medida)
        articulo = findViewById<MaterialAutoCompleteTextView>(R.id.spn_num_articulo)
        cod_color = findViewById<TextInputEditText>(R.id.et_cod_costo)
        detalle = findViewById<TextInputEditText>(R.id.et_details)
        fechaEntrega = findViewById<TextInputEditText>(R.id.et_delivery_date)
        fechaPrueba = findViewById<TextInputEditText>(R.id.et_prueba_date)
        costo = findViewById<TextInputEditText>(R.id.et_costo)
        adelanto = findViewById<TextInputEditText>(R.id.et_adelanto)
        telefono = findViewById<TextInputEditText>(R.id.et_phone_number)
        salir=findViewById(R.id.close_button)
        btn_registrar = findViewById(R.id.btn_add_client)
        tipoViewModel = ViewModelProvider(this).get(TipoViewModel::class.java)
        clienteViewModel = ViewModelProvider(this).get(ClienteViewModel::class.java)
        trabajoViewModel = ViewModelProvider(this).get(TrabajoViewModel::class.java)
    }

    //aqui obtengo la opicion seleccionada en el spinner
    //no funciona V 0.3 :(
    private fun initListeners() {
        tamaño.setOnItemClickListener { parent, view, position, id ->
            val tamañoselec = tamaño.adapter.getItem(position).toString()
            Log.d("SpinnerTamaño", "Seleccionado: $tamañoselec")
        }
        prenda.setOnItemClickListener { parent, view, position, id ->
            val prendselec = prenda.adapter.getItem(position).toString()
            Log.d("SpinnerPrenda", "Seleccionado: $prendselec")
            tipoViewModel.getTipoPorPrenda(prendselec).observe(this@PantallaNuevoCliente){tipo ->
                if (tipo != null) {
                    tipoPrecio = tipo.precio.toString()
                    tipoId = tipo.id_tipo
                    Log.d("SpinnerPrenda", "la prenda es: $prendselec, el precio es: $tipoPrecio con ID: $tipoId -- ${tipo.id_tipo}")
                    costo.setText(tipoPrecio)
                }
            }
        }
        cod_color.addTextChangedListener(object : TextWatcher {
            var actualizando = false  // Para evitar bucles infinitos
            override fun afterTextChanged(s: Editable?) {
                if (actualizando) return
                val texto = s.toString()
                if (!texto.startsWith("COL.") && texto.length == 3 && texto.all { it.isDigit() }) {
                    actualizando = true
                    cod_color.setText("COL.$texto")
                    cod_color.setSelection(cod_color.text!!.length) // Mover cursor al final
                    actualizando = false
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
        /*costo.addTextChangedListener(object : TextWatcher {
            private var isEditing = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isEditing) return
                isEditing = true
                val textoSinFormato = s.toString().replace("S/.", "").replace("S/.","").replace("[^\\d]".toRegex(), "")
                if (textoSinFormato.isNotEmpty()) {
                    val nuevoTexto = "S/. $textoSinFormato"
                    costo.setText(nuevoTexto)
                    costo.setSelection(nuevoTexto.length) // mover cursor al final
                }
                isEditing = false
            }
        })*/
        /*adelanto.addTextChangedListener(object : TextWatcher {
            private var isEditing = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isEditing) return
                isEditing = true
                val textoSinFormato = s.toString().replace("S/.", "").replace("S/.","").replace("[^\\d]".toRegex(), "")
                if (textoSinFormato.isNotEmpty()) {
                    val nuevoTexto = "S/. $textoSinFormato"
                    adelanto.setText(nuevoTexto)
                    adelanto.setSelection(nuevoTexto.length) // mover cursor al final
                }
                val valorAdelanto = textoSinFormato.toDoubleOrNull()
                val textoCosto = costo.text.toString()
                    .replace("S/.", "")
                    .replace("S/","")
                    .replace("[^\\d.]".toRegex(), "")

                val valorCosto = textoCosto.toDoubleOrNull()

                if (valorAdelanto != null && valorCosto != null) {
                    if (valorAdelanto > valorCosto) {
                        adelanto.error = "No puede ser mayor al costo"
                    } else {
                        adelanto.error = null
                    }
                }
                isEditing = false
            }
        })*/
        fechaEntrega.setOnClickListener {
            if(prenda.text.toString().isEmpty()){
                prenda.error = "Primero seleccione una prenda"
            }else {
                mostrarDatePicker(fechaEntrega)
            }
        }
        fechaPrueba.setOnClickListener {
            mostrarDatePicker(fechaPrueba)
        }
        salir.setOnClickListener(){
            finish()
        }
        btn_registrar.setOnClickListener {
            if(camposLlenos(nombre, apellido, medida, cod_color, detalle, fechaEntrega, costo, adelanto, telefono)){
                insertNuevoC()
            }else{
                Toast.makeText(this, "Campos incompletos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun insertNuevoC(){
        try {
            var fechaRegistro: String = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            /*val fechaEntregaDate = formato.parse(fechaEntrega.text.toString().trim())
            val fechaPruebaDate = formato.parse(fechaPrueba.text.toString().trim())

            if(fechaPruebaDate.before(fechaEntregaDate)){
                Toast.makeText(this, "La fecha de prueba debe ser anterior a la de entrega", Toast.LENGTH_SHORT).show()
                fechaPrueba.error
                return
            }*/
            val cod_color_completo: String = articulo.text.toString() + " " + cod_color.text.toString()
            var ID:Int=0
            clienteViewModel.getClientePorNombreYApellido(nombre.text.toString(), apellido.text.toString()).observeOnce(this@PantallaNuevoCliente){idCliente ->
                if (idCliente!=null){
                    Log.d("Insert", "Cliente EXISTE con ID $existeID" + ID.toString())
                    insertarTrabajo(idCliente.id_cliente, cod_color_completo, fechaRegistro)
                    finish()
                    return@observeOnce
                }else{
                    Log.d("Insert", "Cliente NO existe, se insertará uno nuevo")
                    val nuevoCliente = entidadCliente(
                        nombre.text.toString(),
                        apellido.text.toString(),
                        tamaño.text.toString(),
                        telefono.text.toString()
                    )
                    clienteViewModel.insert(nuevoCliente)
                    Toast.makeText(this, "Cliente insertado", Toast.LENGTH_SHORT).show()

                    // Esperar y volver a buscar el cliente recién insertado
                    lifecycleScope.launch {
                        // Esperar medio segundo antes de volver a buscar
                        kotlinx.coroutines.delay(500)

                        clienteViewModel.getClientePorNombreYApellido(nombre.text.toString(), apellido.text.toString())
                            .observeOnce(this@PantallaNuevoCliente) { nuevo ->
                                if (nuevo != null) {
                                    Log.d("Insert", "Cliente INSERTADO con ID: ${nuevo.id_cliente}")
                                    insertarTrabajo(nuevo.id_cliente, cod_color_completo, fechaRegistro)
                                    finish()
                                    return@observeOnce
                                } else {
                                    Log.e("Insert", "No se pudo recuperar el cliente insertado")
                                }
                            }
                    }
                }
            }

            /*buscarCLiente(nombre.text.toString(), apellido.text.toString())
            buscarClientePorNombreApellido(nombre.text.toString(), apellido.text.toString()) { cliente ->
                if (cliente != null) {
                    Log.d("Cliente", "Existe con ID: ${cliente.id_cliente}")
                } else {
                    Log.d("Cliente", "No existe, hay que insertarlo")
                }
            }

            val trabajoNuevo = entidadTrabajo(medida.text.toString(),
                cod_color_completo,
                detalle.text.toString(),
                costo.text.toString().toFloat(),
                adelanto.text.toString().toFloat(),
                fechaRegistro,
                fechaEntrega.text.toString(),
                fechaPrueba.text.toString(),
                "Pendiente de prueba",
                existeID,
                1,
                tipoId
            )

            trabajoViewModel.insert(trabajoNuevo)
            Log.d("Insert", "Trabajo insertado con éxito con ID de cliente $existeID y con tipo ID : $tipoId")*/

        }catch (e: Exception){
            Log.d("Insert", "error"+ e.toString())
        }
    }
    private fun quitarSimboloMoneda(texto: String): String {
        return texto.replace("S/. ", "")
    }
    private fun buscarCLiente(nombre: String, apellido: String): String {
        var clientetraer: String=""
        clienteViewModel.getClientePorNombreYApellido(nombre, apellido)
            .observe(this){cliente ->
            if(cliente!=null){
                IDcli=cliente.id_cliente
                clientetraer = cliente.nombres
                Log.d("Insert", "CLIENTEEE!!!! encontrado con ID $IDcli"+ clientetraer)
            }
        }
        Log.d("Insert", "Cliente encontrado con ID $IDcli"+ clientetraer)
        return clientetraer
    }

    private fun buscarPorID() {
        if (clienteBuscado != -1) {
            clienteViewModel.getClientePorId(clienteBuscado).observe(this) { clienteBuscado ->
                    nombre.setText(clienteBuscado.nombres)
                    apellido.setText(clienteBuscado.apellidos)
                    tamaño.setText(clienteBuscado.tamaño)
                    telefono.setText(clienteBuscado.telefono)
            }
            bloquearTextView(nombre)
            bloquearTextView(apellido)
            bloquearTextView(telefono)
            tamaño.isFocusable = false
            tamaño.isFocusableInTouchMode = false
            tamaño.isCursorVisible = false
            tamaño.keyListener = null
        }
    }

    private fun bloquearTextView(campo: TextInputEditText) {
        campo.isFocusable = false
        campo.isFocusableInTouchMode = false
        campo.isCursorVisible = false
        campo.keyListener = null
    }

    fun <T> LiveData<T>.observeOnce(owner: LifecycleOwner, observer: (T) -> Unit) {
        observe(owner, object : Observer<T> {
            override fun onChanged(t: T) {
                observer(t)
                removeObserver(this)
            }
        })
    }

    private fun insertarTrabajo(clienteId: Int, cod_color_completo: String, fechaRegistro: String) {
        val trabajoNuevo = entidadTrabajo(
            medida.text.toString(),
            cod_color_completo,
            detalle.text.toString(),
            costo.text.toString().toFloat(),
            adelanto.text.toString().toFloat(),
            fechaRegistro,
            fechaEntrega.text.toString(),
            fechaPrueba.text.toString(),
            "Pendiente de prueba",
            clienteId,
            1,        // ID del trabajador fijo
            tipoId
        )

        trabajoViewModel.insert(trabajoNuevo)
        Log.d("Insert", "TRABAJOOOO insertado con cliente ID: $clienteId y tipo ID: $tipoId")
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
    //muestra el el DatePicker en pantalla y lo pone en el textVIew
    private fun mostrarDatePicker(fecha:TextInputEditText) {
        val calendario = Calendar.getInstance()
        val año = calendario.get(Calendar.YEAR)
        val mes = calendario.get(Calendar.MONTH)
        val dia = calendario.get(Calendar.DAY_OF_MONTH)
        val selectorFecha = DatePickerDialog(this, { _, añoSel, mesSel, diaSel ->
            // Formatear fecha como dd/MM/yyyy
            val fechaFormateada = String.format("%02d/%02d/%04d", diaSel, mesSel + 1, añoSel)
            fecha.setText(fechaFormateada)
        }, año, mes, dia)
        // Evitar seleccionar la fecha de hoy
        if(prenda.text.toString()!="Otro"){
            val minDate = Calendar.getInstance()
            minDate.add(Calendar.DAY_OF_MONTH, 1) // +1 día → mañana
            selectorFecha.datePicker.minDate = minDate.timeInMillis
        }
        selectorFecha.show()
    }
    //precargo las opciones de los spinners
    private fun cargarComponentes(spinner: MaterialAutoCompleteTextView, lista: List<String>) {
        val adaptador = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, lista)
        //adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.setAdapter(adaptador)
    }
}