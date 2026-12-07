package com.tfg.truefit.backend.BO;

import java.util.List;

import com.tfg.truefit.backend.DTO.EjercicioDTO;

public interface EjercicioBO {

    List<EjercicioDTO> listar();

    EjercicioDTO obtener(Long id);
}
