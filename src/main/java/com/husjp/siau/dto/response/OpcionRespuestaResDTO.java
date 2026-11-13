package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OpcionRespuestaResDTO {

    private Long id;
    private String codigo;
    private String etiqueta;
    private String valorNumerico;
    private Short orden;
    private Boolean activa;
}
