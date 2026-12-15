package com.husjp.siau.service.impl;

import com.husjp.siau.dto.request.CrearEncuestaRequestDTO;
import com.husjp.siau.dto.request.GuardarRespuestasRequestDTO;
import com.husjp.siau.dto.request.RespuestaRequestDTO;
import com.husjp.siau.dto.response.EncuestaResponseDTO;
import com.husjp.siau.dto.response.RespuestaGuardadaResponseDTO;
import com.husjp.siau.dto.response.RespuestasGuardadasResponseDTO;
import com.husjp.siau.entity.Encuesta;
import com.husjp.siau.entity.EstadoEncuesta;
import com.husjp.siau.entity.ObservacionRespuesta;
import com.husjp.siau.entity.OpcionRespuesta;
import com.husjp.siau.entity.Pregunta;
import com.husjp.siau.entity.Respuesta;
import com.husjp.siau.repository.EncuestaRepository;
import com.husjp.siau.repository.OpcionRespuestaRepository;
import com.husjp.siau.repository.PreguntaRepository;
import com.husjp.siau.repository.RespuestaRepository;
import com.husjp.siau.repository.ServicioEncuestaTipoRepository;
import com.husjp.siau.service.EncuestaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class EncuestaServiceImpl implements EncuestaService {

    private final EncuestaRepository encuestaRepository;
    private final ServicioEncuestaTipoRepository servicioEncuestaTipoRepository;
    private final PreguntaRepository preguntaRepository;
    private final OpcionRespuestaRepository opcionRespuestaRepository;
    private final RespuestaRepository respuestaRepository;

    @Override
    @Transactional
    public EncuestaResponseDTO crearEncuesta(CrearEncuestaRequestDTO request) {
        var configuracion = servicioEncuestaTipoRepository.findActiva(request.getServicioId(), request.getEncuestaTipoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una configuración activa para el servicio y tipo de encuesta indicados"));

        var encuesta = new Encuesta();
        encuesta.setServicioEncuestaTipo(configuracion);
        encuesta.setGenero(request.getGenero());
        encuesta.setEdad(request.getEdad());
        encuesta.setEstado(EstadoEncuesta.BORRADOR);

        return convertirEncuesta(encuestaRepository.saveAndFlush(encuesta));
    }

    @Override
    @Transactional
    public RespuestasGuardadasResponseDTO guardarRespuestas(UUID encuestaId, GuardarRespuestasRequestDTO request) {
        var encuesta = encuestaRepository.findByIdForUpdate(encuestaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Encuesta no encontrada"));
        if (encuesta.getEstado() != EstadoEncuesta.BORRADOR) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Solo se pueden editar encuestas en estado BORRADOR");
        }

        var respuestasSolicitadas = request.getRespuestas();
        Set<UUID> preguntasSolicitadas = new HashSet<>();
        for (var respuesta : respuestasSolicitadas) {
            if (!preguntasSolicitadas.add(respuesta.getPreguntaId())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El lote contiene preguntas repetidas");
            }
        }

        var preguntasContestadas = encuesta.getRespuestas().stream()
                .map(respuesta -> respuesta.getPregunta().getId())
                .collect(Collectors.toSet());
        if (preguntasSolicitadas.stream().anyMatch(preguntasContestadas::contains)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La encuesta ya tiene una respuesta para una de las preguntas");
        }

        UUID tipoEncuestaId = encuesta.getServicioEncuestaTipo().getEncuestaTipo().getId();
        Map<UUID, Pregunta> preguntas = preguntaRepository
                .findActivasByIdsYTipoEncuesta(preguntasSolicitadas, tipoEncuestaId)
                .stream()
                .collect(Collectors.toMap(Pregunta::getId, Function.identity()));
        if (preguntas.size() != preguntasSolicitadas.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Todas las preguntas deben estar activas y pertenecer al tipo de encuesta de la encuesta");
        }

        var nuevasRespuestas = new ArrayList<Respuesta>();
        for (var requestRespuesta : respuestasSolicitadas) {
            Pregunta pregunta = preguntas.get(requestRespuesta.getPreguntaId());
            nuevasRespuestas.add(crearRespuesta(encuesta, pregunta, requestRespuesta));
        }

        var guardadas = respuestaRepository.saveAllAndFlush(nuevasRespuestas);
        encuesta.getRespuestas().addAll(guardadas);
        var resultado = new RespuestasGuardadasResponseDTO();
        resultado.setEncuestaId(encuesta.getId());
        resultado.setRespuestas(guardadas.stream().map(this::convertirRespuesta).toList());
        return resultado;
    }

    private Respuesta crearRespuesta(Encuesta encuesta, Pregunta pregunta, RespuestaRequestDTO request) {
        var respuesta = new Respuesta();
        respuesta.setEncuesta(encuesta);
        respuesta.setPregunta(pregunta);

        switch (pregunta.getTipoRespuesta()) {
            case ESCALA_1_5 -> {
                validarEscala(request, 1, 5);
                respuesta.setValorNumerico(request.getValorNumerico());
            }
            case ESCALA_1_10 -> {
                validarEscala(request, 1, 10);
                respuesta.setValorNumerico(request.getValorNumerico());
            }
            case SI_NO, OPCION_UNICA -> {
                validarOpcion(request);
                OpcionRespuesta opcion = opcionRespuestaRepository
                        .findByIdAndPregunta_IdAndActivaTrue(request.getOpcionId(), pregunta.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "La opción debe estar activa y pertenecer a la pregunta indicada"));
                respuesta.setOpcion(opcion);
            }
            case TEXTO -> {
                validarTexto(request);
                respuesta.setValorTexto(request.getValorTexto().trim());
            }
        }

        if (request.getObservacion() != null && !request.getObservacion().isBlank()) {
            respuesta.setObservacion(crearObservacion(respuesta, request.getObservacion()));
        } else if (requiereObservacion(pregunta, request)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Se requiere una observación para una calificación baja en esta pregunta");
        }
        return respuesta;
    }

    private void validarEscala(RespuestaRequestDTO request, int minimo, int maximo) {
        if (request.getValorNumerico() == null || request.getValorNumerico() < minimo || request.getValorNumerico() > maximo
                || request.getOpcionId() != null || request.getValorTexto() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La respuesta debe contener únicamente un valor numérico entre " + minimo + " y " + maximo);
        }
    }

    private void validarOpcion(RespuestaRequestDTO request) {
        if (request.getOpcionId() == null || request.getValorNumerico() != null || request.getValorTexto() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La respuesta debe contener únicamente el identificador de una opción");
        }
    }

    private void validarTexto(RespuestaRequestDTO request) {
        if (request.getValorTexto() == null || request.getValorTexto().isBlank()
                || request.getValorNumerico() != null || request.getOpcionId() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La respuesta debe contener únicamente texto no vacío");
        }
    }

    private boolean requiereObservacion(Pregunta pregunta, RespuestaRequestDTO request) {
        return Boolean.TRUE.equals(pregunta.getRequiereObservacionBaja())
                && request.getValorNumerico() != null
                && request.getValorNumerico() >= 1
                && request.getValorNumerico() <= 3;
    }

    private ObservacionRespuesta crearObservacion(Respuesta respuesta, String motivo) {
        var observacion = new ObservacionRespuesta();
        observacion.setRespuesta(respuesta);
        observacion.setMotivo(motivo.trim());
        respuesta.setObservacion(observacion);
        return observacion;
    }

    private EncuestaResponseDTO convertirEncuesta(Encuesta encuesta) {
        var response = new EncuestaResponseDTO();
        response.setId(encuesta.getId());
        response.setServicioEncuestaTipoId(encuesta.getServicioEncuestaTipo().getId());
        response.setFecha(encuesta.getFecha());
        response.setGenero(encuesta.getGenero());
        response.setEdad(encuesta.getEdad());
        response.setEstado(encuesta.getEstado());
        response.setCreadaEn(encuesta.getCreadaEn());
        return response;
    }

    private RespuestaGuardadaResponseDTO convertirRespuesta(Respuesta respuesta) {
        var response = new RespuestaGuardadaResponseDTO();
        response.setId(respuesta.getId());
        response.setPreguntaId(respuesta.getPregunta().getId());
        response.setValorNumerico(respuesta.getValorNumerico());
        response.setOpcionId(respuesta.getOpcion() == null ? null : respuesta.getOpcion().getId());
        response.setValorTexto(respuesta.getValorTexto());
        response.setObservacion(respuesta.getObservacion() == null ? null : respuesta.getObservacion().getMotivo());
        response.setRespondidaEn(respuesta.getRespondidaEn());
        return response;
    }
}