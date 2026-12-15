package com.husjp.siau.repository;

import com.husjp.siau.entity.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RespuestaRepository extends JpaRepository<Respuesta, UUID> {

    long countByEncuesta_Id(UUID encuestaId);
}