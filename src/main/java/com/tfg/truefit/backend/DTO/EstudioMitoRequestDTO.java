package com.tfg.truefit.backend.DTO;

import com.tfg.truefit.backend.enums.Resultado;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EstudioMitoRequestDTO {

    private Long studyId;
    private Resultado result;
    private String note;
}