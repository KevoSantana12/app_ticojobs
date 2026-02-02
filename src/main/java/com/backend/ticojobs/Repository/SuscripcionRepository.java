package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuscripcionRepository extends JpaRepository <Suscripcion, Integer> {
}
