package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Calificacion_Calculada")
public class CalificacionCalculada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Calculo_ID")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "FK_Usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "Promedio_Calificacion", precision = 3, scale = 2)
    private BigDecimal promedioCalificacion;

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public BigDecimal getPromedioCalificacion() {
        return promedioCalificacion;
    }

    public void setPromedioCalificacion(BigDecimal promedioCalificacion) {
        this.promedioCalificacion = promedioCalificacion;
    }
}
