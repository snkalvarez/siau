package com.husjp.siau.controllers;

import com.husjp.siau.dto.response.ServicioResDTO;
import com.husjp.siau.service.ServicioService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/servicio")
public class ServicioRestController {

    private final ServicioService servicioService;

    @GetMapping()
    public List<ServicioResDTO> getServicios() {
        return servicioService.getServicios();
    }
}
