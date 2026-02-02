package com.backend.ticojobs.DTO;

import com.backend.ticojobs.Entities.PropuestaLaboral;
import com.backend.ticojobs.Entities.Usuario;
import jakarta.persistence.*;

public class CalificacionObtenidaDTO {
    private Integer id;
    private Integer calificacion;
    private String comentario;
    private int fk_usuario_emisor;
    private int fk_usuario_receptor;
    private int fk_propuestaLaboral;

    public CalificacionObtenidaDTO() {
    }

    public CalificacionObtenidaDTO(Integer id, int fk_propuestaLaboral, int fk_usuario_receptor, String comentario, Integer calificacion, int fk_usuario_emisor) {
        this.id = id;
        this.fk_propuestaLaboral = fk_propuestaLaboral;
        this.fk_usuario_receptor = fk_usuario_receptor;
        this.comentario = comentario;
        this.calificacion = calificacion;
        this.fk_usuario_emisor = fk_usuario_emisor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getFk_propuestaLaboral() {
        return fk_propuestaLaboral;
    }

    public void setFk_propuestaLaboral(int fk_propuestaLaboral) {
        this.fk_propuestaLaboral = fk_propuestaLaboral;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public int getFk_usuario_emisor() {
        return fk_usuario_emisor;
    }

    public void setFk_usuario_emisor(int fk_usuario_emisor) {
        this.fk_usuario_emisor = fk_usuario_emisor;
    }

    public int getFk_usuario_receptor() {
        return fk_usuario_receptor;
    }

    public void setFk_usuario_receptor(int fk_usuario_receptor) {
        this.fk_usuario_receptor = fk_usuario_receptor;
    }
}
