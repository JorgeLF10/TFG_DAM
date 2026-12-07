package com.tfg.truefit.backend.restImpl;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.ContenidoAdminBO;
import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.DTO.EjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.DTO.MitoRequestDTO;
import com.tfg.truefit.backend.rest.AdminContenidoRest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AdminContenidoRestImpl implements AdminContenidoRest {

    private final ContenidoAdminBO contenidoAdminBO;

    @Override
    @ResponseStatus(HttpStatus.CREATED)
    public MitoDTO crearMito(MitoRequestDTO peticion) {
        return contenidoAdminBO.crearMito(peticion);
    }

    @Override
    public MitoDTO actualizarMito(Long id, MitoRequestDTO peticion) {
        return contenidoAdminBO.actualizarMito(id, peticion);
    }

    @Override
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrarMito(Long id) {
        contenidoAdminBO.borrarMito(id);
    }

    @Override
    @ResponseStatus(HttpStatus.CREATED)
    public EjercicioDTO crearEjercicio(EjercicioRequestDTO peticion) {
        return contenidoAdminBO.crearEjercicio(peticion);
    }

    @Override
    public EjercicioDTO actualizarEjercicio(Long id, EjercicioRequestDTO peticion) {
        return contenidoAdminBO.actualizarEjercicio(id, peticion);
    }

    @Override
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrarEjercicio(Long id) {
        contenidoAdminBO.borrarEjercicio(id);
    }
}
