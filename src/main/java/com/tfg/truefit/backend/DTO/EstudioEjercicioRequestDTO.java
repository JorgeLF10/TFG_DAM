package com.tfg.truefit.backend.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EstudioEjercicioRequestDTO {

    private Long studyId;
    private String applicationNote;
}