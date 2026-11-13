package com.husjp.siau.controllers;

import com.husjp.siau.dto.response.EncuestaTipoResDTO;
import com.husjp.siau.service.EncuestaTipoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/encuestaTipo")
public class EncuestaTipoRestController {

    private final EncuestaTipoService encuestaTipoService;

    @GetMapping("/idServicio/{id}")
    public List<EncuestaTipoResDTO> obtenerEncuestaTipo(@PathVariable Long id){
        return encuestaTipoService.obtenerEncuestaTipo(id);
    }
}
