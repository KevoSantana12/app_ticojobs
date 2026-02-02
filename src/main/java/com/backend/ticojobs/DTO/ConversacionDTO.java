package com.backend.ticojobs.DTO;

import java.time.LocalDateTime;

public class ConversacionDTO {

    private Integer id;
    private String mensaje;
    private String room;
    private LocalDateTime fechaHora;

    private int fk_usuario;
    private int fk_propuestalaboral;

    public ConversacionDTO() {
    }

    public ConversacionDTO(String mensaje, String room, LocalDateTime fechaHora, int fk_usuario, int fk_propuestalaboral) {
        this.mensaje = mensaje;
        this.room = room;
        this.fk_usuario = fk_usuario;
        this.fk_propuestalaboral = fk_propuestalaboral;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getFk_usuario() {
        return fk_usuario;
    }

    public void setFk_usuario(int fk_usuario) {
        this.fk_usuario = fk_usuario;
    }

    public int getFk_propuestalaboral() {
        return fk_propuestalaboral;
    }

    public void setFk_propuestalaboral(int fk_propuestalaboral) {
        this.fk_propuestalaboral = fk_propuestalaboral;
    }

    @Override
    public String toString() {
        return "ConversacionDTO{" +
                "id=" + id +
                ", mensaje='" + mensaje + '\'' +
                ", room='" + room + '\'' +
                ", fechaHora=" + fechaHora +
                ", fk_usuario=" + fk_usuario +
                ", fk_propuestalaboral=" + fk_propuestalaboral +
                '}';
    }
}
