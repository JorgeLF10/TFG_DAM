package com.tfg.truefit.backend.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EjercicioDTO {
    private Long id;
    private String name;
    private String description;
    private String muscleGroup;
    private List<EjercicioEstudioDTO> studies;
}
