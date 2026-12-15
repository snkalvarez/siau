package com.husjp.siau.service;

import com.husjp.siau.dto.response.EncuestaTipoResDTO;

import java.util.List;
import java.util.UUID;

public interface EncuestaTipoService {
    List<EncuestaTipoResDTO> obtenerEncuestaTipo(UUID id);
}
