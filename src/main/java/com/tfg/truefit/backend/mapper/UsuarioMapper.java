package com.tfg.truefit.backend.mapper;

import org.springframework.stereotype.Component;

import com.tfg.truefit.backend.DTO.UsuarioDTO;
import com.tfg.truefit.backend.entity.Usuario;

@Component
public class UsuarioMapper {

    public UsuarioDTO toDTO(Usuario u) {
        if (u == null) {
            return null;
        }
        return new UsuarioDTO(u.getId(), u.getNombre(), u.getEmail());
    }
}