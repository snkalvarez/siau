package com.husjp.siau.repository;

import com.husjp.siau.entity.EncuestaTipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EncuestaTipoRepository extends JpaRepository<EncuestaTipo, UUID> {

    List<EncuestaTipo> findByServiciosEncuestas_Servicio_Id(UUID idServicio);
}
