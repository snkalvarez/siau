package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class RespuestaGuardadaResponseDTO {

    private UUID id;
    private UUID preguntaId;
    private Short valorNumerico;
    private UUID opcionId;
    private String valorTexto;
    private String observacion;
    private OffsetDateTime respondidaEn;
}