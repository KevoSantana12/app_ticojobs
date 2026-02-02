package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.PropuestaLaboral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface PropuestaLaboralRepository extends JpaRepository <PropuestaLaboral, Integer> {

    @Modifying
    @Transactional
    @Query (value = "CALL InsertarPropuestaLaboral(:titulo_propuesta, :descripcion_propuesta, :materiales_requeridos, :presupuesto, :pago_hora, :fecha_inicio, :fecha_final, :estatus_propuesta, :fk_empleado, :fk_anuncio)", nativeQuery = true)
    public void crearPropuestaLaboral(
            @Param("titulo_propuesta") String titulo_propuesta,
            @Param("descripcion_propuesta") String descripcion_propuesta,
            @Param("materiales_requeridos") String masteriales_requeridos,
            @Param("presupuesto")BigDecimal presupuesto,
            @Param("pago_hora") BigDecimal pago_hora,
            @Param("fecha_inicio") LocalDate fecha_inicio,
            @Param("fecha_final") LocalDate fecha_final,
            @Param("estatus_propuesta") String estatus_propuesta,
            @Param("fk_empleado") int fk_empleado,
            @Param("fk_anuncio") int fk_anuncio
            );


    @Modifying
    @Transactional
    @Query (value = "CALL EditarPropuestaLaboral( :propuesta_Laboral_id, :titulo_propuesta, :descripcion_propuesta, :materiales_requeridos, :presupuesto, :pago_hora, :fecha_inicio, :fecha_final, :estado_propuesta)", nativeQuery = true)
    public void actualizarPropuestaLaboral(
            @Param("propuesta_Laboral_id") int propuesta_Laboral_id,
            @Param("titulo_propuesta") String titulo_propuesta,
            @Param("descripcion_propuesta") String descripcion_propuesta,
            @Param("materiales_requeridos") String materiales_requeridos,
            @Param("presupuesto") BigDecimal presupuesto,
            @Param("pago_hora") BigDecimal pago_hora,
            @Param("fecha_inicio") LocalDate fecha_inicio,
            @Param("fecha_final") LocalDate fecha_final,
            @Param("estado_propuesta") String estado_propuesta

    );


    
}
