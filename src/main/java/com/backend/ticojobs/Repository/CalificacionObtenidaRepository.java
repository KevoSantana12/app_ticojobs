package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.CalificacionObtenida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CalificacionObtenidaRepository extends JpaRepository <CalificacionObtenida, Integer> {

    @Modifying
    @Transactional
    @Query(value = "CALL InsertarCalificacionObtenida(:calificacion, :comentario, :fk_propuesta_laboral, :fk_usuario_emisor, :fk_usuario_receptor)", nativeQuery = true)
    public void InsertarCalificacion(
        @Param("calificacion") int calificacion,
        @Param("comentario") String comentario,
        @Param("fk_propuesta_laboral") int fk_propuesta_laboral,
        @Param("fk_usuario_emisor") int fk_usuario_emisor,
        @Param("fk_usuario_receptor") int fk_usuario_receptor
    );
}
