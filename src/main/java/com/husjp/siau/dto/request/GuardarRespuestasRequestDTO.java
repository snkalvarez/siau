package com.husjp.siau.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GuardarRespuestasRequestDTO {

    @NotEmpty
    @Valid
    private List<@NotNull RespuestaRequestDTO> respuestas;
}