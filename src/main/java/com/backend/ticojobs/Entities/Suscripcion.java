package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Suscripcion")
public class Suscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Suscripcion_ID")
    private int suscripcion_id;

    @Column(name = "Nombre_Plan")
    private String nombre_plan;

    @Column(name = "Precio", precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "Text")
    private String text;

    public int getSuscripcion_id() {
        return suscripcion_id;
    }

    public void setSuscripcion_ID(int suscripcion_ID) {
        this.suscripcion_id = suscripcion_ID;
    }

    public String getNombre_Plan() {
        return nombre_plan;
    }

    public void setNombre_Plan(String nombre_Plan) {
        this.nombre_plan = nombre_Plan;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
