package com.backend.ticojobs.Entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Conversacion")
public class Conversacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Conversacion_ID")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "FK_Usuario")
    private Usuario usuario;

    @Column(name = "Mensaje", columnDefinition = "TEXT")
    private String mensaje;

    @Column(name = "Room", length = 60, unique = true)
    private String room;

    @ManyToOne
    @JoinColumn(name = "FK_Propuesta_Laboral")
    private PropuestaLaboral propuestaLaboral;

    @Column(name = "Fecha_Hora")
    private LocalDateTime fechaHora;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public PropuestaLaboral getPropuestaLaboral() {
        return propuestaLaboral;
    }

    public void setPropuestaLaboral(PropuestaLaboral propuestaLaboral) {
        this.propuestaLaboral = propuestaLaboral;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
