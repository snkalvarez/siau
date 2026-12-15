package com.husjp.siau.service;

import com.husjp.siau.dto.response.PreguntaResDTO;

import java.util.List;
import java.util.UUID;

public interface PreguntaService {

    List<PreguntaResDTO> obtenerPreguntasActivas(UUID encuestaTipoId);
}
