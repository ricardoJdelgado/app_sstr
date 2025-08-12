package com.example.app_sstr.main.aplicacion_sstr.POJOs;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;
import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;

public class trabajoCompleto {
    @Embedded
    public entidadTrabajo trabajo;

    @Relation(
            parentColumn = "id_cliente",
            entityColumn = "id_cliente"
    )
    public entidadCliente cliente;

    @Relation(
            parentColumn = "id_trabajador",
            entityColumn = "id_trabajador"
    )
    public entidadTrabajador trabajador;

    @Relation(
            parentColumn = "id_tipo",
            entityColumn = "id_tipo"
    )
    public entidadTipo tipo;
}
