package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.AnuncioLaboral;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface AnuncioLaboralRepository extends JpaRepository<AnuncioLaboral, Integer> {

    @Modifying
    @Transactional
    @Query(value = "CALL InsertarAnuncio(:titulo, :descripcion, :metodo_pago, :pago_hora, :fecha_inicio, :fecha_final, :estatus, :presupuesto, :fk_ubicacion, :fk_empleador, :fk_area_laboral)", nativeQuery = true)
    void crearAnuncioLaboral(
            @Param("titulo") String titulo,
            @Param("descripcion") String descripcion,
            @Param("metodo_pago") String metodo_pago,
            @Param("pago_hora") BigDecimal pagoHora,
            @Param("fecha_inicio") LocalDate fechaInicio,
            @Param("fecha_final") LocalDate fechaFinal,
            @Param("estatus") String estatus,
            @Param("presupuesto") BigDecimal presupuesto,
            @Param("fk_ubicacion") int FK_Ubicacion,
            @Param("fk_empleador") int FK_Empleador,
            @Param("fk_area_laboral") int FK_Area_Laboral
    );

    @Modifying
    @Transactional
    @Query(value = "CALL ActualizarAnuncio(:id,  :activo, :titulo, :descripcion, :metodo_pago, :pago_hora, :fecha_inicio, :fecha_final, :presupuesto, :estatus_anuncio,:fk_ubicacion, :fk_empleador, :fk_area_laboral)", nativeQuery = true)
    void actualizarAnuncioLaboral(
            @Param("id") int id,
            @Param("activo") boolean activo,
            @Param("titulo") String titulo,
            @Param("descripcion") String descripcion,
            @Param("metodo_pago") String metodo_pago,
            @Param("pago_hora") BigDecimal pagoHora,
            @Param("fecha_inicio") LocalDate fechaInicio,
            @Param("fecha_final") LocalDate fechaFinal,
            @Param("presupuesto") BigDecimal presupuesto,
            @Param("estatus_anuncio") String estatus_anuncio,
            @Param("fk_ubicacion") int FK_Ubicacion,
            @Param("fk_empleador") int FK_Empleador,
            @Param("fk_area_laboral") int FK_Area_Laboral
    );
}
