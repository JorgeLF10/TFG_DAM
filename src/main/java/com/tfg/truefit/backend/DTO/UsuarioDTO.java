package com.tfg.truefit.backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;
    private String name;
    private String email;
}
