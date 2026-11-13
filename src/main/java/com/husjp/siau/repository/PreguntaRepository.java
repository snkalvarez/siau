package com.husjp.siau.repository;

import com.husjp.siau.entity.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {

    List<Pregunta> findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc(Long encuestaTipoId);
}
