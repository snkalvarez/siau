package com.husjp.siau.repository;

import com.husjp.siau.entity.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface PreguntaRepository extends JpaRepository<Pregunta, UUID> {

    List<Pregunta> findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc(UUID encuestaTipoId);

    @Query("select pregunta from Pregunta pregunta where pregunta.id in :ids " +
            "and pregunta.encuestaTipo.id = :encuestaTipoId and pregunta.activa = true")
    List<Pregunta> findActivasByIdsYTipoEncuesta(@Param("ids") Set<UUID> ids,
                                                 @Param("encuestaTipoId") UUID encuestaTipoId);
}
