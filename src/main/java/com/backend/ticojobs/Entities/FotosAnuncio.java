package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Fotos_Anuncio")
public class FotosAnuncio {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Foto_ID")
    private Integer id;

    @Column(name = "Ruta_Imagen", length = 255)
    private String rutaImagen;

    @ManyToOne
    @JoinColumn(name = "FK_Anuncio", nullable = false)
    private AnuncioLaboral anuncio;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    public AnuncioLaboral getAnuncio() {
        return anuncio;
    }

    public void setAnuncio(AnuncioLaboral anuncio) {
        this.anuncio = anuncio;
    }
}
