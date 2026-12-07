package com.tfg.truefit.backend.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TextoUtilTest {

    @Test
    void quitaTildesYPasaAMinusculas() {
        assertThat(TextoUtil.normalizar("Más Proteína")).isEqualTo("mas proteina");
    }

    @Test
    void tratalaEnheComoNSinTilde() {
        assertThat(TextoUtil.normalizar("AÑO")).isEqualTo("ano");
    }

    @Test
    void textoSinTildesNoCambiaSalvoMayusculas() {
        assertThat(TextoUtil.normalizar("Entrenamiento")).isEqualTo("entrenamiento");
    }
}
