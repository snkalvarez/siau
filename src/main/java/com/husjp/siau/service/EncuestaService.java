package com.husjp.siau.service;

import com.husjp.siau.dto.request.CrearEncuestaRequestDTO;
import com.husjp.siau.dto.request.GuardarRespuestasRequestDTO;
import com.husjp.siau.dto.response.EncuestaResponseDTO;
import com.husjp.siau.dto.response.RespuestasGuardadasResponseDTO;

import java.util.UUID;

public interface EncuestaService {

    EncuestaResponseDTO crearEncuesta(CrearEncuestaRequestDTO request);

    RespuestasGuardadasResponseDTO guardarRespuestas(UUID encuestaId, GuardarRespuestasRequestDTO request);
}