package com.tfg.truefit.backend.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Evidencia {
    ALTA("alta"),
    MEDIA("media"),
    BAJA("baja");

    @JsonValue
    private final String label;
}
