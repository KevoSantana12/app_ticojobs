package com.backend.ticojobs.Entities;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Anuncio_Laboral")
public class AnuncioLaboral {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Anuncio_Laboral_ID")
    private Integer id;

    @Column(name = "Titulo", nullable = false, length = 255)
    private String titulo;

    @Column(name = "Activo", nullable = false)
    private boolean activo;

    @Column(name = "Descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "Metodo_Pago")
    private String metodoPago;

    @Column(name = "Pago_Hora", nullable = false, precision = 10, scale = 2)
    private BigDecimal pagoHora;

    @Column(name = "Fecha_Inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "Fecha_Final", nullable = false)
    private LocalDate fechaFinal;

    @Column(name = "Presupuesto", nullable = false, precision = 10, scale = 2)
    private BigDecimal presupuesto;

    @Column(name = "Estatus_Anuncio")
    private String estatus_anuncio;

    @ManyToOne
    @JoinColumn(name = "FK_Ubicacion", nullable = false)
    private Ubicacion ubicacion;

    @ManyToOne
    @JoinColumn(name = "FK_Empleador", nullable = false)
    private Usuario empleador;

    @ManyToOne
    @JoinColumn(name = "FK_Ocupacion", nullable = false)
    private Ocupacion ocupacion;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Usuario getEmpleador() {
        return empleador;
    }

    public void setEmpleador(Usuario empleador) {
        this.empleador = empleador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public BigDecimal getPagoHora() {
        return pagoHora;
    }

    public void setPagoHora(BigDecimal pagoHora) {
        this.pagoHora = pagoHora;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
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

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEstatus_anuncio() {
        return estatus_anuncio;
    }

    public void setEstatus_anuncio(String estatus_anuncio) {
        this.estatus_anuncio = estatus_anuncio;
    }

    public Ocupacion getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(Ocupacion ocupacion) {
        this.ocupacion = ocupacion;
    }
}
