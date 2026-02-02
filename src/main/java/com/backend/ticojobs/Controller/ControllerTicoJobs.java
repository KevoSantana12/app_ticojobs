package com.backend.ticojobs.Controller;

import com.backend.ticojobs.DTO.*;
import com.backend.ticojobs.Services.TicoJobsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController

@RequestMapping("ticojobs")
public class ControllerTicoJobs {

    @Autowired
    TicoJobsServices ticoJobsServices;


    @PostMapping("/crear_usuario")
    public ResponseEntity<?> crearUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        try {
            ticoJobsServices.crearUsuario(usuarioDTO);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (IllegalArgumentException e) {
            Map<String, Object> body = new HashMap<>();
            body.put("status", 400);
            body.put("error", "Bad Request");
            body.put("message", e.getMessage());
            body.put("timestamp", LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        } catch (Exception e) {
            Map<String, Object> body = new HashMap<>();
            body.put("status", 500);
            body.put("error", "Internal Server Error");
            body.put("message", "Error interno del servidor al crear usuario");
            body.put("timestamp", LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }
    }

    @PutMapping("/actualizar_usuario")
    public ResponseEntity<?> actualizarUsuario(@RequestBody UsuarioDTO usuarioActualizableDTO) {
        try {
            ticoJobsServices.actualizarUsuario(usuarioActualizableDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {
            // Captura lo que MySQL SIGNAL lanzó
            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @PostMapping("/crear_anuncio")
    public ResponseEntity<?> crearAnuncio(@RequestBody AnuncioDTO anuncioDTO) {
        System.out.println(anuncioDTO.toString());
        try {
            ticoJobsServices.crearAnuncio(anuncioDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @PutMapping("/actualizar_anuncio")
    public ResponseEntity<?> actualizarPropuestaLaboral(@RequestBody AnuncioDTO anuncioActualizableDTO) {
        try {
            ticoJobsServices.editarAnuncio(anuncioActualizableDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {
            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }


    @PostMapping("/crear_fotos")
    public ResponseEntity<?> crearFotos(@RequestBody FotosAnuncioDTO fotosAnuncioDTO) {
        try {
            ticoJobsServices.crearFotosAnuncio(fotosAnuncioDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @PutMapping("/editar_fotos")
    public ResponseEntity<?> editarFotos(@RequestBody FotosAnuncioDTO fotosAnuncioDTO) {
        try {
            ticoJobsServices.editarFotosAnuncio(fotosAnuncioDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @DeleteMapping("/eliminar_fotos")
    public ResponseEntity<?> eliminarFotos(@RequestBody FotosAnuncioDTO fotosAnuncioDTO) {
        try {
            ticoJobsServices.eliminarFotosAnuncio(fotosAnuncioDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }



    @PostMapping("/crear_propuesta")
    public ResponseEntity<?> crearPropuesta(@RequestBody PropuestaLaboralDTO propuestaLaboralDTO) {
        try {
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {
            ticoJobsServices.crearPropuestaLaboral(propuestaLaboralDTO);
            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }


    @PutMapping("/actualizar_propuesta")
    public ResponseEntity<?> actualizarPropuesta(@RequestBody PropuestaLaboralDTO propuestaLaboralDTO) {
        try {
            ticoJobsServices.editarPropuestaLaboral(propuestaLaboralDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }


    @PostMapping("/crear_conversacion")
    public ResponseEntity<?> crearConversacion(@RequestBody ConversacionDTO conversacionDTO) {
        try {
            ticoJobsServices.crearConversacion(conversacionDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @PostMapping("/crear_calificacion")
    public ResponseEntity<?> crearCalificacionObtenida(@RequestBody CalificacionObtenidaDTO calificacionObtenidaDTO) {
        try {
            ticoJobsServices.crearCalificacionObtenidad(calificacionObtenidaDTO);
            return ResponseEntity.ok().build();
        } catch (DataAccessException ex) {

            String mensaje = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }
}
