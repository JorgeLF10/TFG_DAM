package com.tfg.truefit.backend.BO;

import java.util.List;

import com.tfg.truefit.backend.DTO.MitoDTO;

public interface MitoBO {

    List<MitoDTO> listar();

    MitoDTO obtener(Long id);

    List<MitoDTO> buscar(String texto);

    List<MitoDTO> listarPorCategoria(String categoria);

    List<String> categorias();
}
