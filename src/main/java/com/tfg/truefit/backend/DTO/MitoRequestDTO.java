package com.tfg.truefit.backend.DTO;

import java.util.List;

import com.tfg.truefit.backend.enums.Evidencia;
import com.tfg.truefit.backend.enums.Veredicto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MitoRequestDTO {

    private String question;
    private Veredicto verdict;
    private Evidencia evidence;
    private String summary;
    private String category;
    private List<EstudioMitoRequestDTO> studies;
}