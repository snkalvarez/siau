package com.husjp.siau.repository;

import com.husjp.siau.entity.OpcionRespuesta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OpcionRespuestaRepository extends JpaRepository<OpcionRespuesta, UUID> {

    List<OpcionRespuesta> findByPregunta_IdAndPregunta_ActivaTrueAndActivaTrueOrderByOrdenAsc(UUID preguntaId);

    Optional<OpcionRespuesta> findByIdAndPregunta_IdAndActivaTrue(UUID id, UUID preguntaId);
}