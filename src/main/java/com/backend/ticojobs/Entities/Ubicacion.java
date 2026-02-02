package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Ubicacion")
public class Ubicacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Ubicacion_ID")
    int ubicacion_id;

    @Column(name = "Provincia")
    String provincia;

    @Column(name = "Canton")
    String canton;

    @Column(name = "Districto")
    String districto;

    @Column(name = "Detalles")
    String detalles;

    @Column(name = "Coordenadas")
    String coordenadas;


    public int getUbicacion_id() {
        return ubicacion_id;
    }

    public void setUbicacion_ID(int ubicacion_id) {
        this.ubicacion_id = ubicacion_id;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }

    public String getCanton() {
        return canton;
    }

    public void setCanton(String canton) {
        this.canton = canton;
    }

    public String getDistricto() {
        return districto;
    }

    public void setDistricto(String districto) {
        this.districto = districto;
    }
}
