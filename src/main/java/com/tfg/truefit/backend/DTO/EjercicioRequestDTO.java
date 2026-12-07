package com.tfg.truefit.backend.DTO;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EjercicioRequestDTO {

    private String name;
    private String description;
    private String muscleGroup;
    private List<EstudioEjercicioRequestDTO> studies;
}
