package com.backend.ticojobs.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PropuestaLaboralDTO {
    private int id;
    private String tituloPropuesta;
    private String descripcionPropuesta;
    private String materialesRequeridos;
    private BigDecimal presupuesto;
    private BigDecimal pagoHora;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;
    private String estado_propuesta;
    private int fk_empleado;
    private int fk_anuncio;

    public PropuestaLaboralDTO() {
    }

    public PropuestaLaboralDTO(String tituloPropuesta, String descripcionPropuesta, String materialesRequeridos, BigDecimal presupuesto, BigDecimal pagoHora, LocalDate fechaInicio, LocalDate fechaFinal, String estado_propuesta, int fk_empleado, int fk_anuncio) {
        this.tituloPropuesta = tituloPropuesta;
        this.descripcionPropuesta = descripcionPropuesta;
        this.materialesRequeridos = materialesRequeridos;
        this.presupuesto = presupuesto;
        this.pagoHora = pagoHora;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.estado_propuesta = estado_propuesta;
        this.fk_empleado = fk_empleado;
        this.fk_anuncio = fk_anuncio;
    }

    public PropuestaLaboralDTO(int id, String tituloPropuesta, String descripcionPropuesta, String materialesRequeridos, BigDecimal presupuesto, BigDecimal pagoHora, LocalDate fechaInicio, LocalDate fechaFinal, String estado_propuesta) {
        this.id = id;
        this.tituloPropuesta = tituloPropuesta;
        this.descripcionPropuesta = descripcionPropuesta;
        this.materialesRequeridos = materialesRequeridos;
        this.presupuesto = presupuesto;
        this.pagoHora = pagoHora;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.estado_propuesta = estado_propuesta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTituloPropuesta() {
        return tituloPropuesta;
    }

    public void setTituloPropuesta(String tituloPropuesta) {
        this.tituloPropuesta = tituloPropuesta;
    }

    public String getDescripcionPropuesta() {
        return descripcionPropuesta;
    }

    public void setDescripcionPropuesta(String descripcionPropuesta) {
        this.descripcionPropuesta = descripcionPropuesta;
    }

    public String getMaterialesRequeridos() {
        return materialesRequeridos;
    }

    public void setMaterialesRequeridos(String materialesRequeridos) {
        this.materialesRequeridos = materialesRequeridos;
    }

    public BigDecimal getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(BigDecimal presupuesto) {
        this.presupuesto = presupuesto;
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

    public String getEstado_propuesta() {
        return estado_propuesta;
    }

    public void setEstado_propuesta(String estado_propuesta) {
        this.estado_propuesta = estado_propuesta;
    }

    public int getFk_empleado() {
        return fk_empleado;
    }

    public void setFk_empleado(int fk_empleado) {
        this.fk_empleado = fk_empleado;
    }

    public int getFk_anuncio() {
        return fk_anuncio;
    }

    public void setFk_anuncio(int fk_anuncio) {
        this.fk_anuncio = fk_anuncio;
    }

    @Override
    public String toString() {
        return "PropuestaLaboralDTO{" +
                "id=" + id +
                ", tituloPropuesta='" + tituloPropuesta + '\'' +
                ", descripcionPropuesta='" + descripcionPropuesta + '\'' +
                ", materialesRequeridos='" + materialesRequeridos + '\'' +
                ", presupuesto=" + presupuesto +
                ", pagoHora=" + pagoHora +
                ", fechaInicio=" + fechaInicio +
                ", fechaFinal=" + fechaFinal +
                ", estado='" + estado_propuesta + '\'' +
                ", fk_empleado=" + fk_empleado +
                ", fk_anuncio=" + fk_anuncio +
                '}';
    }
}
