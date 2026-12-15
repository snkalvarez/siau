package com.husjp.siau.service.impl;

import com.husjp.siau.config.ModelMapperConfig;
import com.husjp.siau.dto.response.OpcionRespuestaResDTO;
import com.husjp.siau.dto.response.PreguntaResDTO;
import com.husjp.siau.repository.OpcionRespuestaRepository;
import com.husjp.siau.repository.PreguntaRepository;
import com.husjp.siau.service.PreguntaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class PreguntaServiceImpl implements PreguntaService {

    private final PreguntaRepository preguntaRepository;
    private final OpcionRespuestaRepository opcionRespuestaRepository;
    private final ModelMapperConfig modelMapperConfig;

    @Override
    public List<PreguntaResDTO> obtenerPreguntasActivas(UUID encuestaTipoId) {
        return preguntaRepository.findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc(encuestaTipoId)
                .stream()
                .map(pregunta -> modelMapperConfig.modelMapper().map(pregunta, PreguntaResDTO.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<OpcionRespuestaResDTO> obtenerOpcionesActivas(UUID preguntaId) {
        return opcionRespuestaRepository.findByPregunta_IdAndPregunta_ActivaTrueAndActivaTrueOrderByOrdenAsc(preguntaId)
                .stream()
                .map(opcion -> modelMapperConfig.modelMapper().map(opcion, OpcionRespuestaResDTO.class))
                .toList();
    }
}
