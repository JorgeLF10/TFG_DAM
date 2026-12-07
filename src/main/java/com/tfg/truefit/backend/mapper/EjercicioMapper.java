package com.tfg.truefit.backend.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.DTO.EjercicioEstudioDTO;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.entity.Ejercicio;
import com.tfg.truefit.backend.entity.EjercicioEstudio;

@Component
public class EjercicioMapper {

    public EjercicioDTO toDTO(Ejercicio ej) {
        if (ej == null) {
            return null;
        }
        List<EjercicioEstudioDTO> estudios = ej.getEstudios() == null
                ? List.of()
                : ej.getEstudios().stream().map(this::toEstudioDTO).toList();

        return new EjercicioDTO(
                ej.getId(),
                ej.getNombre(),
                ej.getDescripcion(),
                ej.getGrupoMuscular(),
                estudios);
    }

    public EjercicioEstudioDTO toEstudioDTO(EjercicioEstudio ee) {
        EstudioCientifico e = ee.getEstudio();
        return new EjercicioEstudioDTO(
                e.getId(),
                e.getTitulo(),
                e.getAutores(),
                e.getAño(),
                e.getRevista(),
                e.getUrl(),
                ee.getNotaAplicacion());
    }
}
