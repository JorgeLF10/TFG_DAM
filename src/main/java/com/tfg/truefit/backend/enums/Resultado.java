package com.tfg.truefit.backend.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Resultado {
    APOYA("apoya"),
    CONTRADICE("contradice"),
    NEUTRAL("neutral");

    @JsonValue
    private final String label;
}
