package com.husjp.siau.dto.response;

import com.husjp.siau.entity.EstadoEncuesta;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class EncuestaResponseDTO {

    private UUID id;
    private UUID servicioEncuestaTipoId;
    private OffsetDateTime fecha;
    private String genero;
    private Short edad;
    private EstadoEncuesta estado;
    private OffsetDateTime creadaEn;
}