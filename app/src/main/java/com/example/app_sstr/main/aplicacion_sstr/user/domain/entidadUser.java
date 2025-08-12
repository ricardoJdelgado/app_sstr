package com.example.app_sstr.main.aplicacion_sstr.user.domain;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;

@Entity(tableName = "users",
    foreignKeys = {
        @ForeignKey(entity = entidadTrabajador.class,
                parentColumns = "id_trabajador",
                childColumns = "id_trabajador",
                onDelete = ForeignKey.CASCADE)
    },
    indices = {
        @Index("id_trabajador")

    }
)
public class entidadUser {
    @PrimaryKey(autoGenerate = true)
    private Integer id_user;
    private String usuario;
    private String contraseña;
    private String nivel;
    private Integer id_trabajador;

    public entidadUser(String usuario, String contraseña, String nivel, Integer id_trabajador) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.nivel = nivel;
        this.id_trabajador = id_trabajador;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public Integer getId_trabajador() {
        return id_trabajador;
    }

    public void setId_trabajador(Integer id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    @Override
    public String toString() {
        return "entidadUser{" +
                "id_user=" + id_user +
                ", usario='" + usuario + '\'' +
                ", contraseña='" + contraseña + '\'' +
                ", nivel='" + nivel + '\'' +
                ", id_cliente=" + id_trabajador +
                '}';
    }
}
