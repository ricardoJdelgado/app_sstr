package com.example.app_sstr.main.aplicacion_sstr.POJOs;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;

public class trabajoConTipo {
    @Embedded
    public entidadTrabajo trabajo;

    @Relation(
            parentColumn = "id_tipo",
            entityColumn = "id_tipo"
    )
    public entidadTipo tipo;
}
