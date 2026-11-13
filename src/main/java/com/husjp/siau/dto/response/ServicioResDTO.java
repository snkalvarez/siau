package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ServicioResDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Boolean activo;
}
