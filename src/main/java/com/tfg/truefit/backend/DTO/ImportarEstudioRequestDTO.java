package com.tfg.truefit.backend.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ImportarEstudioRequestDTO {

    private String doi;
    private String resumen;
}