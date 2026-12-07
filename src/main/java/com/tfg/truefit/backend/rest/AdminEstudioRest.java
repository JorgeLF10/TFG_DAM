package com.tfg.truefit.backend.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tfg.truefit.backend.DTO.EstudioDTO;
import com.tfg.truefit.backend.DTO.ImportarEstudioRequestDTO;

public interface AdminEstudioRest {

    @PostMapping("/api/admin/estudios/importar")
    EstudioDTO importar(@RequestBody ImportarEstudioRequestDTO peticion);
}