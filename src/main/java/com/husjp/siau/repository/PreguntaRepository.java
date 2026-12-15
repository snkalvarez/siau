package com.husjp.siau.repository;

import com.husjp.siau.entity.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PreguntaRepository extends JpaRepository<Pregunta, UUID> {

    List<Pregunta> findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc(UUID encuestaTipoId);
}
