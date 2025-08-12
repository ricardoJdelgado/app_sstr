package com.example.app_sstr.main.aplicacion_sstr.tipo.domain;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tipo")
public class entidadTipo {
    @PrimaryKey(autoGenerate = true)
    private Integer id_tipo;
    private String prenda;
    private String descripcion;
    private int precio;

    public entidadTipo(String prenda, String descripcion, int precio) {
        this.prenda = prenda;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public Integer getId_tipo() {
        return id_tipo;
    }

    public void setId_tipo(Integer id_tipo) {
        this.id_tipo = id_tipo;
    }

    public String getPrenda() {
        return prenda;
    }

    public void setPrenda(String prenda) {
        this.prenda = prenda;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() { return precio; }

    public void setPrecio(int precio) { this.precio = precio; }

    @Override
    public String toString() {
        return "entidadTipo{" +
                "id_tipo=" + id_tipo +
                ", prenda='" + prenda + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                '}';
    }
}
