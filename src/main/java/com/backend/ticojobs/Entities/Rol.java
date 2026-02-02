package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Rol")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Rol_ID;

    @Column(name = "Nombre")
    private String Nombre;
}
