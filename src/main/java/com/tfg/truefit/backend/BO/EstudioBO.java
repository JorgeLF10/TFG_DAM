package com.tfg.truefit.backend.BO;

import java.util.List;

import com.tfg.truefit.backend.DTO.EstudioDTO;

public interface EstudioBO {

    List<EstudioDTO> listar();

    EstudioDTO obtener(Long id);
}