package com.husjp.siau.service.impl;

import com.husjp.siau.config.ModelMapperConfig;
import com.husjp.siau.dto.response.EncuestaTipoResDTO;
import com.husjp.siau.repository.EncuestaTipoRepository;
import com.husjp.siau.service.EncuestaTipoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class EncuestaTipoServiceImpl implements EncuestaTipoService {

    private EncuestaTipoRepository encuestaTipoRepository;
    private ModelMapperConfig modelMapperConfig;

    @Override
    public List<EncuestaTipoResDTO> obtenerEncuestaTipo(UUID id){
        var encuestaTipo = encuestaTipoRepository.findByServiciosEncuestas_Servicio_Id(id);
        return encuestaTipo.stream()
                .map(encuestaT -> modelMapperConfig.modelMapper().map(encuestaT, EncuestaTipoResDTO.class))
                .toList();
    }
}
