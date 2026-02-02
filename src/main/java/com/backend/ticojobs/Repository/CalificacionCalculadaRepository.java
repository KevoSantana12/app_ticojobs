package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.CalificacionCalculada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalificacionCalculadaRepository extends JpaRepository <CalificacionCalculada, Integer> {
}
