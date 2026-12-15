package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class EncuestaTipoResDTO {

    private UUID id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Boolean activo;
    private OffsetDateTime actualizadoEn;

}
