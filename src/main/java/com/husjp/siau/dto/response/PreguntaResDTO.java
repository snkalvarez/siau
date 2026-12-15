package com.husjp.siau.dto.response;

import com.husjp.siau.entity.TipoRespuesta;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@NoArgsConstructor
@Getter
@Setter
public class PreguntaResDTO {

    private UUID id;
    private String numero;
    private String codigo;
    private String enunciado;
    private TipoRespuesta tipoRespuesta;
    private Boolean obligatoria;
    private Boolean requiereObservacionBaja;
    private Boolean activa;

}
