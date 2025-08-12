package com.example.app_sstr.main.aplicacion_sstr.trabajo.domain;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;

@Entity(tableName = "trabajos",
    foreignKeys = {
        @ForeignKey(entity = entidadCliente.class,
                parentColumns = "id_cliente",
                childColumns = "id_cliente",
                onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = entidadTrabajador.class,
                parentColumns = "id_trabajador",
                childColumns = "id_trabajador",
                onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = entidadTipo.class,
                parentColumns = "id_tipo",
                childColumns = "id_tipo",
                onDelete = ForeignKey.CASCADE),
    },
    indices = {
        @Index("id_trabajador"),
        @Index("id_cliente"),
        @Index("id_tipo")
    }
)
public class entidadTrabajo {
    @PrimaryKey(autoGenerate = true)
    private Integer id_trabajo;
    private String medidas;
    private String codcol_tela;
    private String detalles;
    private Float costo;
    private Float adelanto;
    @ColumnInfo(name = "fecha_registro")
    private String fecharegistro;
    @ColumnInfo(name = "fecha_entrega")
    private String fechaentrega;
    @ColumnInfo(name = "fecha_prueba")
    private String fechaprueba;
    private String estado;
    private Integer id_cliente;
    private Integer id_trabajador;
    private Integer id_tipo;

    public entidadTrabajo(String medidas, String codcol_tela, String detalles, Float costo, Float adelanto, String fecharegistro, String fechaentrega, String fechaprueba, String estado, Integer id_cliente, Integer id_trabajador, Integer id_tipo) {
        this.medidas = medidas;
        this.codcol_tela = codcol_tela;
        this.detalles = detalles;
        this.costo = costo;
        this.adelanto = adelanto;
        this.fecharegistro = fecharegistro;
        this.fechaentrega = fechaentrega;
        this.fechaprueba = fechaprueba;
        this.estado = estado;
        this.id_cliente = id_cliente;
        this.id_trabajador = id_trabajador;
        this.id_tipo = id_tipo;
    }

    public Integer getId_trabajo() {
        return id_trabajo;
    }

    public void setId_trabajo(Integer id_trabajo) {
        this.id_trabajo = id_trabajo;
    }

    public String getMedidas() {
        return medidas;
    }

    public void setMedidas(String medidas) {
        this.medidas = medidas;
    }

    public String getCodcol_tela() {
        return codcol_tela;
    }

    public void setCodcol_tela(String codcol_tela) {
        this.codcol_tela = codcol_tela;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public Float getCosto() {
        return costo;
    }

    public void setCosto(Float costo) {
        this.costo = costo;
    }

    public Float getAdelanto() {
        return adelanto;
    }

    public void setAdelanto(Float adelanto) {
        this.adelanto = adelanto;
    }

    public String getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(String fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public String getFechaentrega() {
        return fechaentrega;
    }

    public void setFechaentrega(String fechaentrega) {
        this.fechaentrega = fechaentrega;
    }

    public String getFechaprueba() {
        return fechaprueba;
    }

    public void setFechaprueba(String fechaprueba) {
        this.fechaprueba = fechaprueba;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public Integer getId_trabajador() {
        return id_trabajador;
    }

    public void setId_trabajador(Integer id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    public Integer getId_tipo() {
        return id_tipo;
    }

    public void setId_tipo(Integer id_tipo) {
        this.id_tipo = id_tipo;
    }

    @Override
    public String toString() {
        return "entidadTrabajo{" +
                "id_trabajo=" + id_trabajo +
                ", medidas='" + medidas + '\'' +
                ", codcol_tela='" + codcol_tela + '\'' +
                ", detalles='" + detalles + '\'' +
                ", costo=" + costo +
                ", adelanto=" + adelanto +
                ", fecharegistro='" + fecharegistro + '\'' +
                ", fechaentrega='" + fechaentrega + '\'' +
                ", fechaconclusion='" + fechaprueba + '\'' +
                ", estado='" + estado + '\'' +
                ", id_cliente=" + id_cliente +
                ", id_trabajador=" + id_trabajador +
                ", id_tipo=" + id_tipo +
                '}';
    }
}
