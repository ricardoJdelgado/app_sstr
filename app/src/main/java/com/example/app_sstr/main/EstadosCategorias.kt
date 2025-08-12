package com.example.app_sstr.main

sealed class  EstadosCategorias{
    object PendientePrueba : EstadosCategorias()
    object EnTrabajo : EstadosCategorias()
    object Terminado : EstadosCategorias()


}