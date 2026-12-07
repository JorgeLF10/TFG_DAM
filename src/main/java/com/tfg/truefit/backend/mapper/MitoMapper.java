package com.tfg.truefit.backend.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.DTO.MitoEstudioDTO;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.entity.Mito;
import com.tfg.truefit.backend.entity.MitoEstudio;

@Component
public class MitoMapper {

    public MitoDTO toDTO(Mito m) {
        if (m == null) {
            return null;
        }
        List<MitoEstudioDTO> estudios = m.getEstudios() == null
                ? List.of()
                : m.getEstudios().stream().map(this::toEstudioDTO).toList();

        return new MitoDTO(
                m.getId(),
                m.getPregunta(),
                m.getVeredicto(),
                m.getEvidencia(),
                m.getFechaRevision(),
                m.getResumen(),
                m.getCategoria(),
                estudios);
    }

    public MitoEstudioDTO toEstudioDTO(MitoEstudio me) {
        EstudioCientifico e = me.getEstudio();
        return new MitoEstudioDTO(
                e.getId(),
                e.getTitulo(),
                e.getAutores(),
                e.getAño(),
                e.getRevista(),
                e.getUrl(),
                me.getResultado(),
                me.getNota());
    }
}
