package com.husjp.siau.service.impl;

import com.husjp.siau.config.ModelMapperConfig;
import com.husjp.siau.dto.response.ServicioResDTO;
import com.husjp.siau.repository.ServicioRepository;
import com.husjp.siau.service.ServicioService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ServicioServiceImp  implements ServicioService {

    private ServicioRepository servicioRepository;
    private ModelMapperConfig modelMapperConfig;

    @Override
    public List<ServicioResDTO> getServicios() {
        var servicios = servicioRepository.findByActivoTrue();
        return servicios.stream()
                .map(servicio -> modelMapperConfig.modelMapper().map(servicio, ServicioResDTO.class))
                .toList();
    }
}
