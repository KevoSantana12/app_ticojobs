package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "AreaLaboral")
public class Ocupacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Area_Laboral_ID")
    private Integer id;

    @Column(name = "Nombre_Area", length = 255)
    private String nombreArea;

    @Column(name = "Es_Otro")
    private Boolean es_otro;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreArea() {
        return nombreArea;
    }

    public void setNombreArea(String nombreArea) {
        this.nombreArea = nombreArea;
    }

    public Boolean getEs_Otro() {
        return es_otro;
    }

    public void setEs_Otro(Boolean es_Otro) {
        es_otro = es_Otro;
    }
}
