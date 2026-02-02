package com.backend.ticojobs.DTO;

public class FotosAnuncioDTO {

    private int foto_id;
    private String rutaImagen;
    private int fk_anuncio;

    public FotosAnuncioDTO() {
    }

    public FotosAnuncioDTO(String rutaImagen, int fk_anuncio) {
        this.rutaImagen = rutaImagen;
        this.fk_anuncio = fk_anuncio;
    }

    public FotosAnuncioDTO(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    public FotosAnuncioDTO(int foto_id) {
        this.foto_id = foto_id;
    }

    public int getFoto_id() {
        return foto_id;
    }

    public void setFoto_id(int foto_id) {
        this.foto_id = foto_id;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    public int getFk_anuncio() {
        return fk_anuncio;
    }

    public void setFK_Anuncio(int fk_anuncio) {
        this.fk_anuncio = fk_anuncio;
    }

    @Override
    public String toString() {
        return "FotosAnuncioDTO{" +
                "foto_ID=" + foto_id +
                ", rutaImagen='" + rutaImagen + '\'' +
                ", FK_Anuncio=" + fk_anuncio +
                '}';
    }
}
