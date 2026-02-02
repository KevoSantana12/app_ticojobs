package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.Ubicacion;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UbicacionRepository extends JpaRepository <Ubicacion, Integer> {

    @Modifying
    @Transactional
    @Query(value = "CALL ubicacion(:provincia, :canton, :districto, :detalles ,:coordenadas)", nativeQuery = true)
    public void insertarUbicacion (
        @Param("provincia") String provincia,
        @Param("canton") String canton,
        @Param("districto") String districto,
        @Param("detalles") String detalles,
        @Param("coordenadas") String coordendas
    );
}
