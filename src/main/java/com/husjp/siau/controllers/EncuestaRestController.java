package com.husjp.siau.controllers;

import com.husjp.siau.dto.request.CrearEncuestaRequestDTO;
import com.husjp.siau.dto.request.GuardarRespuestasRequestDTO;
import com.husjp.siau.dto.response.EncuestaResponseDTO;
import com.husjp.siau.dto.response.RespuestasGuardadasResponseDTO;
import com.husjp.siau.service.EncuestaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/encuestas")
public class EncuestaRestController {

    private final EncuestaService encuestaService;

    @PostMapping
    public ResponseEntity<EncuestaResponseDTO> crearEncuesta(@Valid @RequestBody CrearEncuestaRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(encuestaService.crearEncuesta(request));
    }

    @PostMapping("/{id}/respuestas")
    public ResponseEntity<RespuestasGuardadasResponseDTO> guardarRespuestas(
            @PathVariable UUID id,
            @Valid @RequestBody GuardarRespuestasRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(encuestaService.guardarRespuestas(id, request));
    }
}