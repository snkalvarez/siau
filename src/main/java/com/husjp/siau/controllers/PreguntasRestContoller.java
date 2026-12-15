package com.husjp.siau.controllers;

import com.husjp.siau.dto.response.OpcionRespuestaResDTO;
import com.husjp.siau.dto.response.PreguntaResDTO;
import com.husjp.siau.service.PreguntaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/preguntas")
public class PreguntasRestContoller {

    private final PreguntaService preguntaService;

    @GetMapping("/encuestaTipo/{id}")
    public List<PreguntaResDTO> obtenerPreguntasActivas(@PathVariable UUID id) {
        return preguntaService.obtenerPreguntasActivas(id);
    }

    @GetMapping("/{id}/opciones")
    public List<OpcionRespuestaResDTO> obtenerOpcionesActivas(@PathVariable UUID id) {
        return preguntaService.obtenerOpcionesActivas(id);
    }
}
