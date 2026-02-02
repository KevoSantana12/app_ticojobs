package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Propuesta_Laboral")
public class PropuestaLaboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Propuesta_Laboral_ID")
    private Integer id;

    @Column(name = "Titulo_Propuesta", length = 255)
    private String tituloPropuesta;

    @Column(name = "Descripcion_Propuesta", columnDefinition = "TEXT")
    private String descripcionPropuesta;

    @Column(name = "Materiales_Requeridos", columnDefinition = "TEXT")
    private String materialesRequeridos;

    @Column(name = "Presupuesto", precision = 10, scale = 2)
    private BigDecimal presupuesto;

    @Column(name = "Pago_Hora", precision = 10, scale = 2)
    private BigDecimal pagoHora;

    @Column(name = "Fecha_Inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "Fecha_Final", nullable = false)
    private LocalDate fechaFinal;

    @Column(name = "Estado")
    private String estado;

    @Column(name = "Estatus_Propuesta")
    private String Estatus_Propuesta;

    @ManyToOne
    @JoinColumn(name = "Fk_Empleado")
    private Usuario empleado;

    @ManyToOne
    @JoinColumn(name = "Fk_Anuncio")
    private AnuncioLaboral anuncio;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMaterialesRequeridos() {
        return materialesRequeridos;
    }

    public void setMaterialesRequeridos(String materialesRequeridos) {
        this.materialesRequeridos = materialesRequeridos;
    }

    public String getDescripcionPropuesta() {
        return descripcionPropuesta;
    }

    public void setDescripcionPropuesta(String descripcionPropuesta) {
        this.descripcionPropuesta = descripcionPropuesta;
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

    public Usuario getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Usuario empleado) {
        this.empleado = empleado;
    }

    public AnuncioLaboral getAnuncio() {
        return anuncio;
    }

    public void setAnuncio(AnuncioLaboral anuncio) {
        this.anuncio = anuncio;
    }

    public String getTituloPropuesta() {
        return tituloPropuesta;
    }

    public void setTituloPropuesta(String tituloPropuesta) {
        this.tituloPropuesta = tituloPropuesta;
    }
}
