package com.tfg.truefit.backend.DTO;

import java.time.LocalDate;
import java.util.List;

import com.tfg.truefit.backend.enums.Evidencia;
import com.tfg.truefit.backend.enums.Veredicto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MitoDTO {
    private Long id;
    private String question;
    private Veredicto verdict;
    private Evidencia evidence;
    private LocalDate reviewedAt;
    private String summary;
    private String category;
    private List<MitoEstudioDTO> studies;
}