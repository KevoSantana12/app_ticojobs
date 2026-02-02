package com.backend.ticojobs.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AnuncioDTO {
    @JsonProperty("id")
    private int id;
    private String titulo;
    private boolean activo;
    private String descripcion;
    private String metodoPago;
    private BigDecimal pagoHora;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;
    private String estatus;
    private BigDecimal presupuesto;
    private Integer fk_ubicacion;
    private Integer fk_empleador;
    private Integer  fk_ocupacion;

    public AnuncioDTO() {
    }

    public AnuncioDTO(Integer fk_ocupacion, BigDecimal presupuesto, String metodoPago, int id, String titulo, boolean activo, String descripcion, BigDecimal pagoHora, LocalDate fechaInicio, LocalDate fechaFinal, String estatus, Integer fk_ubicacion, Integer fk_empleador) {
        this.fk_ocupacion = fk_ocupacion;
        this.presupuesto = presupuesto;
        this.metodoPago = metodoPago;
        this.id = id;
        this.titulo = titulo;
        this.activo = activo;
        this.descripcion = descripcion;
        this.pagoHora = pagoHora;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.estatus = estatus;
        this.fk_ubicacion = fk_ubicacion;
        this.fk_empleador = fk_empleador;
    }

    public AnuncioDTO(int id, String titulo, LocalDate fechaFinal, Integer fk_ocupacion, boolean activo, String descripcion, String metodoPago, BigDecimal pagoHora, LocalDate fechaInicio, Integer fk_ubicacion, Integer fk_empleador, BigDecimal presupuesto, String estatus) {
        this.id = id;
        this.titulo = titulo;
        this.fechaFinal = fechaFinal;
        this.fk_ocupacion = fk_ocupacion;
        this.activo = activo;
        this.descripcion = descripcion;
        this.metodoPago = metodoPago;
        this.pagoHora = pagoHora;
        this.fechaInicio = fechaInicio;
        this.fk_ubicacion = fk_ubicacion;
        this.fk_empleador = fk_empleador;
        this.presupuesto = presupuesto;
        this.estatus = estatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public BigDecimal getPagoHora() {
        return pagoHora;
    }

    public void setPagoHora(BigDecimal pagoHora) {
        this.pagoHora = pagoHora;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(LocalDate fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public BigDecimal getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(BigDecimal presupuesto) {
        this.presupuesto = presupuesto;
    }

    public int getFk_ubicacion() {
        return fk_ubicacion;
    }

    public void setFk_ubicacion(int fk_ubicacion) {
        this.fk_ubicacion = fk_ubicacion;
    }

    public int getFk_empleador() {
        return fk_empleador;
    }

    public void setFk_empleador(int fk_empleador) {
        this.fk_empleador = fk_empleador;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public Integer getFk_ocupacion() {
        return fk_ocupacion;
    }

    public void setFk_ocupacion(Integer fk_ocupacion) {
        this.fk_ocupacion = fk_ocupacion;
    }

    public void setFk_ubicacion(Integer fk_ubicacion) {
        this.fk_ubicacion = fk_ubicacion;
    }

    public void setFk_empleador(Integer fk_empleador) {
        this.fk_empleador = fk_empleador;
    }

    @Override
    public String toString() {
        return "AnuncioDTO{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", activo=" + activo +
                ", descripcion='" + descripcion + '\'' +
                ", metodoPago='" + metodoPago + '\'' +
                ", pagoHora=" + pagoHora +
                ", fechaInicio=" + fechaInicio +
                ", fechaFinal=" + fechaFinal +
                ", estatus='" + estatus + '\'' +
                ", presupuesto=" + presupuesto +
                ", fk_ubicacion=" + fk_ubicacion +
                ", fk_empleador=" + fk_empleador +
                ", fk_ocupacion=" + fk_ocupacion +
                '}';
    }
}
