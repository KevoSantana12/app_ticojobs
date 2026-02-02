package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Calificacion_Obtenida")
public class CalificacionObtenida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Calificacion_ID")
    private Integer id;

    @Column(name = "Calificacion")
    private Integer calificacion;

    @Column(name = "Comentario", columnDefinition = "TEXT")
    private String comentario;

    @ManyToOne
    @JoinColumn(name = "FK_Usuario_Emisor", nullable = false)
    private Usuario usuario_emisor;

    @ManyToOne
    @JoinColumn(name = "FK_Usuario_Receptor", nullable = false)
    private Usuario usuario_receptor;

    @ManyToOne
    @JoinColumn(name = "FK_Propuesta_Laboral", nullable = false)
    private PropuestaLaboral propuestaLaboral;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public PropuestaLaboral getPropuestaLaboral() {
        return propuestaLaboral;
    }

    public void setPropuestaLaboral(PropuestaLaboral propuestaLaboral) {
        this.propuestaLaboral = propuestaLaboral;
    }

    public Usuario getUsuario_emisor() {
        return usuario_emisor;
    }

    public void setUsuario_emisor(Usuario usuario_emisor) {
        this.usuario_emisor = usuario_emisor;
    }

    public Usuario getUsuario_receptor() {
        return usuario_receptor;
    }

    public void setUsuario_receptor(Usuario usuario_receptor) {
        this.usuario_receptor = usuario_receptor;
    }
}
