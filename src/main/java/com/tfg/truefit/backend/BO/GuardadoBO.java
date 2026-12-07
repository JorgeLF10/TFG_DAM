package com.tfg.truefit.backend.BO;

import java.util.List;

import com.tfg.truefit.backend.DTO.MitoDTO;

public interface GuardadoBO {

    List<MitoDTO> listar(Long usuarioId);

    void guardar(Long usuarioId, Long mitoId);

    void quitar(Long usuarioId, Long mitoId);
}
