package com.tfg.truefit.backend.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.tfg.truefit.backend.DTO.MitoDTO;

public interface MitoRest {

    @GetMapping("/api/mitos")
    List<MitoDTO> listar(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "category", required = false) String category);

    @GetMapping("/api/mitos/{id}")
    MitoDTO obtener(@PathVariable("id") Long id);

    @GetMapping("/api/categorias")
    List<String> categorias();
}
