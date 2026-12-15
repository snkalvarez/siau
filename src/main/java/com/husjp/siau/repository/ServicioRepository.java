package com.husjp.siau.repository;

import com.husjp.siau.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ServicioRepository extends JpaRepository<Servicio, UUID> {

    List<Servicio> findByActivoTrue();
}
