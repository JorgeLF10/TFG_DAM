package com.tfg.truefit.backend.restImpl;

import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.EstudioImportBO;
import com.tfg.truefit.backend.DTO.EstudioDTO;
import com.tfg.truefit.backend.DTO.ImportarEstudioRequestDTO;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;
import com.tfg.truefit.backend.mapper.EstudioMapper;
import com.tfg.truefit.backend.rest.AdminEstudioRest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AdminEstudioRestImpl implements AdminEstudioRest {

    private final EstudioImportBO estudioImportBO;
    private final EstudioMapper estudioMapper;

    @Override
    public EstudioDTO importar(ImportarEstudioRequestDTO peticion) {
        if (peticion.getDoi() == null || peticion.getDoi().isBlank()) {
            throw new PeticionInvalidaException("El DOI es obligatorio");
        }
        if (peticion.getResumen() == null || peticion.getResumen().isBlank()) {
            throw new PeticionInvalidaException("El resumen es obligatorio");
        }
        return estudioMapper.toDTO(estudioImportBO.importarPorDoi(peticion.getDoi(), peticion.getResumen().trim()));
    }
}