package com.tfg.truefit.backend.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tfg.truefit.backend.DTO.EstudioDTO;

public interface EstudioRest {

    @GetMapping("/api/estudios")
    List<EstudioDTO> listar();

    @GetMapping("/api/estudios/{id}")
    EstudioDTO obtener(@PathVariable("id") Long id);
}
