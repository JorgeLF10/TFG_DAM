package com.tfg.truefit.backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EjercicioEstudioDTO {
    private Long id;
    private String title;
    private String authors;
    private Integer year;
    private String journal;
    private String url;
    private String applicationNote;
}
