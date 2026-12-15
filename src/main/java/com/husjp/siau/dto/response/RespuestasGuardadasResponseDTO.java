package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class RespuestasGuardadasResponseDTO {

    private UUID encuestaId;
    private List<RespuestaGuardadaResponseDTO> respuestas;
}