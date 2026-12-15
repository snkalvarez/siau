package com.husjp.siau.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CrearEncuestaRequestDTO {

    @NotNull
    private UUID servicioId;

    @NotNull
    private UUID encuestaTipoId;

    @Size(max = 1)
    private String genero;

    private Short edad;
}