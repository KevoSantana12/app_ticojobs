package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.Conversacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ConversacionRepository extends JpaRepository <Conversacion, Integer> {

    @Modifying
    @Transactional
    @Query(value = "CALL InsertarConversacion(:mensaje, :room, :fk_usuario, :fk_propuesta)", nativeQuery = true)
    public void createConversacion(
            @Param("mensaje") String mensaje,
            @Param("room") String room,
            @Param("fk_usuario") int fk_usuario,
            @Param("fk_propuesta") int fk_propuesta
    );
}
