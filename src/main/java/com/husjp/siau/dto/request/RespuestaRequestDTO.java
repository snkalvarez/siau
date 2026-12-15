package com.husjp.siau.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RespuestaRequestDTO {

    @NotNull
    private UUID preguntaId;

    private Short valorNumerico;
    private UUID opcionId;
    private String valorTexto;
    private String observacion;
}