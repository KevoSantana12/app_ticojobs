package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface UsuarioRepository extends JpaRepository < Usuario , Integer> {

    @Modifying
    @Transactional
    @Query(value = "CALL InsertarUsuarioDTO(:nombre, :apellido1, :telefono, :email, :contrasena, :fk_rol)", nativeQuery = true)
    void insertarUsuarioDTO(
            @Param("nombre") String nombre,
            @Param("apellido1") String apellido1,
            @Param("telefono") String telefono,
            @Param("email") String email,
            @Param("contrasena") String contrasena,
            @Param("fk_rol") int fk_rol
    );

    @Modifying
    @Transactional
    @Query(value = "CALL ActualizarUsuarioCompleto(:usuarioId, :nombre, :apellido1, :apellido2, :activo, :identificacion, :fotoPerfil, :fechaNacimiento, :descripcion, :genero, :telefono, :email, :contrasena, :fkUbicacion, :fkOcupacion, :fkSuscripcion, :fkRol)", nativeQuery = true)
    void actualizarUsuarioCompleto(
            @Param("usuarioId") Integer usuarioId,
            @Param("nombre") String nombre,
            @Param("apellido1") String apellido1,
            @Param("apellido2") String apellido2,
            @Param("activo") Boolean activo,
            @Param("identificacion") String identificacion,
            @Param("fotoPerfil") String fotoPerfil,
            @Param("fechaNacimiento") LocalDate fechaNacimiento,
            @Param("descripcion") String descripcion,
            @Param("genero") String genero,
            @Param("telefono") String telefono,
            @Param("email") String email,
            @Param("contrasena") String contrasena,
            @Param("fkUbicacion") Integer fkUbicacion,
            @Param("fkOcupacion") Integer fkOcupacion,
            @Param("fkSuscripcion") Integer fkSuscripcion,
            @Param("fkRol") Integer fkRol
    );


//    @Modifying
//    @Transactional
//    @Query(value = "CALL InsertarUsuario(:nombre, :apellido1, :apellido2, :activo, :rol, :identificacion, :fotoPerfil, :titulo, :fechaNacimiento, :descripcion, :genero, :telefono, :email, :contrasena, :fkUbicacion, :fkAreaLaboral, :fkSuscripcion)", nativeQuery = true)
//    void insertarUsuario(
//            @Param("nombre") String nombre,
//            @Param("apellido1") String apellido1,
//            @Param("apellido2") String apellido2,
//            @Param("activo") boolean activo,
//            @Param("rol") String rol,
//            @Param("identificacion") String identificacion,
//            @Param("fotoPerfil") String fotoPerfil,
//            @Param("titulo") String titulo,
//            @Param("fechaNacimiento") java.sql.Date fechaNacimiento,
//            @Param("descripcion") String descripcion,
//            @Param("genero") String genero,
//            @Param("telefono") String telefono,
//            @Param("email") String email,
//            @Param("contrasena") String contrasena,
//            @Param("fkUbicacion") Integer fkUbicacion,
//            @Param("fkAreaLaboral") Integer fkAreaLaboral,
//            @Param("fkSuscripcion") Integer fkSuscripcion
//    );
}

