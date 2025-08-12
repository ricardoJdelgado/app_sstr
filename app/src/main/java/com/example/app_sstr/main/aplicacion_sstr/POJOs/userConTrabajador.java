package com.example.app_sstr.main.aplicacion_sstr.POJOs;

import androidx.room.Embedded;
import androidx.room.Relation;


import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.user.domain.entidadUser;

public class userConTrabajador {
    @Embedded
    public entidadUser user;

    @Relation(
            parentColumn = "id_trabajador",
            entityColumn = "id_trabajador"
    )
    public entidadTrabajador trabajador;
}
