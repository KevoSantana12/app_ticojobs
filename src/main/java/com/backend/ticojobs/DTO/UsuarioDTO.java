package com.backend.ticojobs.DTO;

import java.sql.Date;
import java.time.LocalDate;


public class UsuarioDTO {

    private Integer id;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private Boolean activo;
    private String identificacion;
    private String fotoPerfil;
    private LocalDate fechaNacimiento;
    private String descripcion;
    private String genero;
    private String telefono;
    private String email;
    private String contrasena;
    private Integer fk_ubicacion;
    private Integer fk_ocupacion;
    private Integer fk_suscripcion;
    private Integer fk_rol;

    public UsuarioDTO() {
    }

    public UsuarioDTO(String nombre, String apellido1, String telefono, String email, Integer fk_rol, String contrasena) {
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.telefono = telefono;
        this.email = email;
        this.fk_rol = fk_rol;
        this.contrasena = contrasena;
    }

    public UsuarioDTO(Integer id, String nombre, String apellido1, String apellido2, Boolean activo, String identificacion, String fotoPerfil, LocalDate fechaNacimiento, String descripcion, String genero, String telefono, String email, String contrasena, Integer fk_ubicacion, Integer fk_ocupacion, Integer fk_suscripcion, Integer fk_rol) {
        this.id = id;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.activo = activo;
        this.identificacion = identificacion;
        this.fotoPerfil = fotoPerfil;
        this.fechaNacimiento = fechaNacimiento;
        this.descripcion = descripcion;
        this.genero = genero;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
        this.fk_ubicacion = fk_ubicacion;
        this.fk_ocupacion = fk_ocupacion;
        this.fk_suscripcion = fk_suscripcion;
        this.fk_rol = fk_rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getFk_ubicacion() {
        return fk_ubicacion;
    }

    public void setFk_ubicacion(int fk_ubicacion) {
        this.fk_ubicacion = fk_ubicacion;
    }

    public Integer getFk_suscripcion() {
        return fk_suscripcion;
    }

    public void setFk_suscripcion(int fk_suscripcion) {
        this.fk_suscripcion = fk_suscripcion;
    }

    public Integer getFk_rol() {
        return fk_rol;
    }

    public void setFk_rol(int fk_rol) {
        this.fk_rol = fk_rol;
    }

    public Integer getFk_ocupacion() {
        return fk_ocupacion;
    }

    public void setFk_ocupacion(int fk_ocupacion) {
        this.fk_ocupacion = fk_ocupacion;
    }
}
