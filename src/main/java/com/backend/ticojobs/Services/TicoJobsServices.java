package com.backend.ticojobs.Services;

import com.backend.ticojobs.DTO.*;
import com.backend.ticojobs.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicoJobsServices {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    UbicacionRepository ubicacionRepository;

    @Autowired
    AnuncioLaboralRepository anuncioRepository;

    @Autowired
    FotosAnuncioRepository fotosAnuncioRepository;

    @Autowired
    PropuestaLaboralRepository propuestaLaboralRepository;

    @Autowired
    ConversacionRepository conversacionRepository;

    @Autowired
    CalificacionObtenidaRepository calificacionObtenidaRepository;

    public void crearUsuario (UsuarioDTO usuarioDTO){

        usuarioRepository.insertarUsuarioDTO(
                usuarioDTO.getNombre(),
                usuarioDTO.getApellido1(),
                usuarioDTO.getTelefono(),
                usuarioDTO.getEmail(),
                usuarioDTO.getContrasena(),
                usuarioDTO.getFk_rol()
        );
    }


    public void crearUbicacion (UbicacionDTO ubicacionDTO) {
        ubicacionRepository.insertarUbicacion(
                    ubicacionDTO.getProvincia(),
                    ubicacionDTO.getCanton(),
                    ubicacionDTO.getDistricto(),
                    ubicacionDTO.getDetalles(),
                    ubicacionDTO.getCoordenadas()
            );
    }

    public void actualizarUsuario (UsuarioDTO usuarioActualizableDTO) {
        usuarioRepository.actualizarUsuarioCompleto(
                usuarioActualizableDTO.getId(),
                usuarioActualizableDTO.getNombre(),
                usuarioActualizableDTO.getApellido1(),
                usuarioActualizableDTO.getApellido2(),
                usuarioActualizableDTO.getActivo(),
                usuarioActualizableDTO.getIdentificacion(),
                usuarioActualizableDTO.getFotoPerfil(),
                usuarioActualizableDTO.getFechaNacimiento(),
                usuarioActualizableDTO.getDescripcion(),
                usuarioActualizableDTO.getGenero(),
                usuarioActualizableDTO.getTelefono(),
                usuarioActualizableDTO.getEmail(),
                usuarioActualizableDTO.getContrasena(),
                usuarioActualizableDTO.getFk_ubicacion(),
                usuarioActualizableDTO.getFk_ocupacion(),
                usuarioActualizableDTO.getFk_suscripcion(),
                usuarioActualizableDTO.getFk_rol()
        );
    }

    public void crearAnuncio (AnuncioDTO anuncioDTO) {
        anuncioRepository.crearAnuncioLaboral(
                anuncioDTO.getTitulo(),
                anuncioDTO.getDescripcion(),
                anuncioDTO.getMetodoPago(),
                anuncioDTO.getPagoHora(),
                anuncioDTO.getFechaInicio(),
                anuncioDTO.getFechaFinal(),
                anuncioDTO.getEstatus(),
                anuncioDTO.getPresupuesto(),
                anuncioDTO.getFk_ubicacion(),
                anuncioDTO.getFk_empleador(),
                anuncioDTO.getFk_ocupacion()
        );
    }

    public void editarAnuncio(AnuncioDTO anuncioDTO){
        anuncioRepository.actualizarAnuncioLaboral(
                anuncioDTO.getId(),
                anuncioDTO.isActivo(),
                anuncioDTO.getTitulo(),
                anuncioDTO.getDescripcion(),
                anuncioDTO.getMetodoPago(),
                anuncioDTO.getPagoHora(),
                anuncioDTO.getFechaInicio(),
                anuncioDTO.getFechaFinal(),
                anuncioDTO.getPresupuesto(),
                anuncioDTO.getEstatus(),
                anuncioDTO.getFk_ubicacion(),
                anuncioDTO.getFk_empleador(),
                anuncioDTO.getFk_ocupacion()

        );
    }

    public void crearFotosAnuncio(FotosAnuncioDTO fotosAnuncioDTO){
        fotosAnuncioRepository.crearFotosAnuncio(
                fotosAnuncioDTO.getRutaImagen(),
                fotosAnuncioDTO.getFk_anuncio()
        );
    }

    public void editarFotosAnuncio(FotosAnuncioDTO fotosAnuncioDTO) {
        fotosAnuncioRepository.editarFotosAnuncio(
                fotosAnuncioDTO.getFoto_id(),
                fotosAnuncioDTO.getRutaImagen()
        );
    }

    public void eliminarFotosAnuncio(FotosAnuncioDTO fotosAnuncioDTO){
        fotosAnuncioRepository.eliminarFotosAnuncio(fotosAnuncioDTO.getFoto_id());
    }

    public void crearPropuestaLaboral(PropuestaLaboralDTO propuestaLaboralDTO){
        propuestaLaboralRepository.crearPropuestaLaboral(
                propuestaLaboralDTO.getTituloPropuesta(),
                propuestaLaboralDTO.getDescripcionPropuesta(),
                propuestaLaboralDTO.getMaterialesRequeridos(),
                propuestaLaboralDTO.getPresupuesto(),
                propuestaLaboralDTO.getPagoHora(),
                propuestaLaboralDTO.getFechaInicio(),
                propuestaLaboralDTO.getFechaFinal(),
                propuestaLaboralDTO.getEstado_propuesta(),
                propuestaLaboralDTO.getFk_empleado(),
                propuestaLaboralDTO.getFk_anuncio()
        );
    }

    public void editarPropuestaLaboral(PropuestaLaboralDTO propuestaLaboralDTO){
        propuestaLaboralRepository.actualizarPropuestaLaboral(
                propuestaLaboralDTO.getId(),
                propuestaLaboralDTO.getTituloPropuesta(),
                propuestaLaboralDTO.getDescripcionPropuesta(),
                propuestaLaboralDTO.getMaterialesRequeridos(),
                propuestaLaboralDTO.getPresupuesto(),
                propuestaLaboralDTO.getPagoHora(),
                propuestaLaboralDTO.getFechaInicio(),
                propuestaLaboralDTO.getFechaFinal(),
                propuestaLaboralDTO.getEstado_propuesta()
        );
    }

    public void crearConversacion(ConversacionDTO conversacionDTO) {
        conversacionRepository.createConversacion(
                conversacionDTO.getMensaje(),
                conversacionDTO.getRoom(),
                conversacionDTO.getFk_usuario(),
                conversacionDTO.getFk_usuario()
        );
    }

    public void crearCalificacionObtenidad(CalificacionObtenidaDTO calificacionObtenidaDTO){
        calificacionObtenidaRepository.InsertarCalificacion(
                calificacionObtenidaDTO.getCalificacion(),
                calificacionObtenidaDTO.getComentario(),
                calificacionObtenidaDTO.getFk_usuario_emisor(),
                calificacionObtenidaDTO.getFk_propuestaLaboral(),
                calificacionObtenidaDTO.getFk_usuario_receptor()
        );
    }
}
