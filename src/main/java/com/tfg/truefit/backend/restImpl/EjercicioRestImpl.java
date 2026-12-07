package com.tfg.truefit.backend.restImpl;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.EjercicioBO;
import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.rest.EjercicioRest;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class EjercicioRestImpl implements EjercicioRest {

    private final EjercicioBO ejercicioBO;

    @Override
    public List<EjercicioDTO> listar() {
        return ejercicioBO.listar();
    }

    @Override
    public EjercicioDTO obtener(Long id) {
        return ejercicioBO.obtener(id);
    }
}
