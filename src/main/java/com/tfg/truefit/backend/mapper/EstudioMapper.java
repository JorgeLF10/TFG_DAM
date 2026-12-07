package com.tfg.truefit.backend.mapper;

import org.springframework.stereotype.Component;

import com.tfg.truefit.backend.DTO.EstudioDTO;
import com.tfg.truefit.backend.entity.EstudioCientifico;

@Component
public class EstudioMapper {

    public EstudioDTO toDTO(EstudioCientifico e) {
        if (e == null) {
            return null;
        }
        return new EstudioDTO(
                e.getId(),
                e.getTitulo(),
                e.getAutores(),
                e.getAño(),
                e.getRevista(),
                e.getDoi(),
                e.getUrl(),
                e.getResumen());
    }
}
