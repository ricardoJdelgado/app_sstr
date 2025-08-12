package com.example.app_sstr.main.aplicacion_sstr.cliente.domain;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cliente")
public class entidadCliente {
    @PrimaryKey(autoGenerate = true)
    private Integer id_cliente;
    private String nombres;
    private String apellidos;
    private String tamaño;
    private String telefono;

    public entidadCliente(String nombres, String apellidos, String tamaño, String telefono) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tamaño = tamaño;
        this.telefono = telefono;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "entidadCliente{" +
                "id_cliente=" + id_cliente +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", tamaño='" + tamaño + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
