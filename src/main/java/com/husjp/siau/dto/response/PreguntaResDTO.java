package com.husjp.siau.dto.response;

import com.husjp.siau.entity.TipoRespuesta;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PreguntaResDTO {

    private Long id;
    private String numero;
    private String codigo;
    private String enunciado;
    private TipoRespuesta tipoRespuesta;
    private Boolean obligatoria;
    private Boolean requiereObservacionBaja;
    private Boolean activa;

}
