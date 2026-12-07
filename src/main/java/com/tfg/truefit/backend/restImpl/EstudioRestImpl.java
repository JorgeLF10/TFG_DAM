package com.tfg.truefit.backend.restImpl;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.EstudioBO;
import com.tfg.truefit.backend.DTO.EstudioDTO;
import com.tfg.truefit.backend.rest.EstudioRest;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class EstudioRestImpl implements EstudioRest {

    private final EstudioBO estudioBO;

    @Override
    public List<EstudioDTO> listar() {
        return estudioBO.listar();
    }

    @Override
    public EstudioDTO obtener(Long id) {
        return estudioBO.obtener(id);
    }
}
