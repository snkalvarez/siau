package com.husjp.siau.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class OpcionRespuestaResDTO {

    private UUID id;
    private String codigo;
    private String etiqueta;
    private String valorNumerico;
    private Short orden;
    private Boolean activa;
}
