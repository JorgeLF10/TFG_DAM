package com.tfg.truefit.backend.rest;

import java.util.List;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.tfg.truefit.backend.DTO.MitoDTO;

public interface GuardadoRest {

    @GetMapping("/api/guardados")
    List<MitoDTO> listar(Jwt jwt);

    @PutMapping("/api/guardados/{mitoId}")
    void guardar(@PathVariable("mitoId") Long mitoId, Jwt jwt);

    @DeleteMapping("/api/guardados/{mitoId}")
    void quitar(@PathVariable("mitoId") Long mitoId, Jwt jwt);
}