package com.backend.ticojobs.Repository;

import com.backend.ticojobs.Entities.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface RolRepository extends JpaRepository<Rol, Integer> {

}
