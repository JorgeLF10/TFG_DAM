package com.tfg.truefit.backend.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tfg.truefit.backend.DTO.EjercicioDTO;

public interface EjercicioRest {

    @GetMapping("/api/ejercicios")
    List<EjercicioDTO> listar();

    @GetMapping("/api/ejercicios/{id}")
    EjercicioDTO obtener(@PathVariable("id") Long id);
}