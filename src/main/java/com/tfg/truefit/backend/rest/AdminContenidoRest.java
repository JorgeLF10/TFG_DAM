package com.tfg.truefit.backend.rest;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.DTO.EjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.DTO.MitoRequestDTO;

public interface AdminContenidoRest {

    @PostMapping("/api/admin/mitos")
    MitoDTO crearMito(@RequestBody MitoRequestDTO peticion);

    @PutMapping("/api/admin/mitos/{id}")
    MitoDTO actualizarMito(@PathVariable("id") Long id, @RequestBody MitoRequestDTO peticion);

    @DeleteMapping("/api/admin/mitos/{id}")
    void borrarMito(@PathVariable("id") Long id);

    @PostMapping("/api/admin/ejercicios")
    EjercicioDTO crearEjercicio(@RequestBody EjercicioRequestDTO peticion);

    @PutMapping("/api/admin/ejercicios/{id}")
    EjercicioDTO actualizarEjercicio(@PathVariable("id") Long id, @RequestBody EjercicioRequestDTO peticion);

    @DeleteMapping("/api/admin/ejercicios/{id}")
    void borrarEjercicio(@PathVariable("id") Long id);
}