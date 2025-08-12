package com.example.app_sstr.main.aplicacion_sstr.trabajador.domain;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "trabajador")
public class entidadTrabajador {
    @PrimaryKey(autoGenerate = true)
    private Integer id_trabajador;
    private String nombre;
    private String contacto;
    private String especialidad;

    public entidadTrabajador(String nombre, String contacto, String especialidad) {
        this.nombre = nombre;
        this.contacto = contacto;
        this.especialidad = especialidad;
    }

    public Integer getId_trabajador() {
        return id_trabajador;
    }
    public void setId_trabajador(Integer id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }


    @Override
    public String toString() {
        return "entidadTrabajador{" +
                "id_trabajador=" + id_trabajador +
                ", nombre='" + nombre + '\'' +
                ", contacto='" + contacto + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
