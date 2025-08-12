package com.example.app_sstr.main.aplicacion_sstr.POJOs;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;

import java.util.List;

public class clienteConTrabajo {
    @Embedded
    public entidadCliente cliente;
    @Relation(
            parentColumn = "id_cliente", // Columna FK en entidadCliente
            entityColumn = "id_cliente"   // Columna PK en entidadTrabajo
    )
    public List<entidadTrabajo> trabajos;
}
