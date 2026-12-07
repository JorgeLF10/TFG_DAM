package com.tfg.truefit.backend.DTO;

import com.tfg.truefit.backend.enums.Resultado;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MitoEstudioDTO {
    private Long id;
    private String title;
    private String authors;
    private Integer year;
    private String journal;
    private String url;
    private Resultado result;
    private String note;
}
