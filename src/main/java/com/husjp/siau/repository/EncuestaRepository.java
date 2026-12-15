package com.husjp.siau.repository;

import com.husjp.siau.entity.Encuesta;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface EncuestaRepository extends JpaRepository<Encuesta, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select encuesta from Encuesta encuesta where encuesta.id = :id")
    Optional<Encuesta> findByIdForUpdate(@Param("id") UUID id);
}