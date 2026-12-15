package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ServicioResDTO {

    private UUID id;
    private String nombre;
    private String descripcion;
    private Boolean activo;
}
