package com.husjp.siau.service;

import com.husjp.siau.dto.response.EncuestaTipoResDTO;

import java.util.List;

public interface EncuestaTipoService {
    List<EncuestaTipoResDTO> obtenerEncuestaTipo(Long id);
}
