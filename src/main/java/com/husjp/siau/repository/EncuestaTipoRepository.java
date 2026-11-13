package com.husjp.siau.repository;

import com.husjp.siau.entity.EncuestaTipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EncuestaTipoRepository extends JpaRepository<EncuestaTipo, Long> {

    List<EncuestaTipo> findByServiciosEncuestas_Servicio_Id(Long idServicio);
}
