package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.FotosAnuncio;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FotosAnuncioRepository extends JpaRepository <FotosAnuncio, Integer> {


    @Modifying
    @Transactional
    @Query(value = "CALL InsertarFotoAnuncio(:rutaImagen, :FK_Anuncio)", nativeQuery = true)
    public void crearFotosAnuncio(
            @Param("rutaImagen") String rutaImagen,
            @Param("FK_Anuncio") int FK_Anuncio
    );

    @Modifying
    @Transactional
    @Query(value = "CALL EditarFotoAnuncio( :foto_ID, :rutaImagen)", nativeQuery = true)
    public void editarFotosAnuncio(
            @Param("foto_ID") int foto_ID,
            @Param("rutaImagen") String rutaImagen
    );

    @Modifying
    @Transactional
    @Query(value = "CALL EliminarFotoAnuncio (:foto_ID)", nativeQuery = true)
    public void eliminarFotosAnuncio(
            @Param("foto_ID") int foto_ID
    );
}
