package com.tfg.truefit.backend.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Veredicto {
    VERDADERO("verdadero"),
    FALSO("falso"),
    A_MEDIAS("a medias");

    @JsonValue
    private final String label;
}
