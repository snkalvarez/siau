package com.husjp.siau.service;

import com.husjp.siau.dto.response.PreguntaResDTO;

import java.util.List;

public interface PreguntaService {

    List<PreguntaResDTO> obtenerPreguntasActivas(Long encuestaTipoId);
}
