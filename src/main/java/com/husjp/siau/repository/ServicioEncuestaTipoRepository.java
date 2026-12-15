package com.husjp.siau.repository;

import com.husjp.siau.entity.ServicioEncuestaTipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ServicioEncuestaTipoRepository extends JpaRepository<ServicioEncuestaTipo, UUID> {

    @Query("select configuracion from ServicioEncuestaTipo configuracion " +
            "join fetch configuracion.servicio servicio " +
            "join fetch configuracion.encuestaTipo tipo " +
            "where servicio.id = :servicioId and tipo.id = :encuestaTipoId " +
            "and configuracion.activo = true and servicio.activo = true and tipo.activo = true")
    Optional<ServicioEncuestaTipo> findActiva(@Param("servicioId") UUID servicioId,
                                              @Param("encuestaTipoId") UUID encuestaTipoId);
}