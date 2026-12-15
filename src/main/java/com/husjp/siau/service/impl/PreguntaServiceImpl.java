package com.husjp.siau.service.impl;

import com.husjp.siau.config.ModelMapperConfig;
import com.husjp.siau.dto.response.PreguntaResDTO;
import com.husjp.siau.repository.PreguntaRepository;
import com.husjp.siau.service.PreguntaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class PreguntaServiceImpl implements PreguntaService {

    private final PreguntaRepository preguntaRepository;
    private final ModelMapperConfig modelMapperConfig;

    @Override
    public List<PreguntaResDTO> obtenerPreguntasActivas(UUID encuestaTipoId) {
        return preguntaRepository.findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc(encuestaTipoId)
                .stream()
                .map(pregunta -> modelMapperConfig.modelMapper().map(pregunta, PreguntaResDTO.class))
                .toList();
    }
}
