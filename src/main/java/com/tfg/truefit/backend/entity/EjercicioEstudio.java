package com.tfg.truefit.backend.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "ejercicio_estudio")
@Getter
@Setter
@NoArgsConstructor
public class EjercicioEstudio {

    @EmbeddedId
    private EjercicioEstudioId id = new EjercicioEstudioId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ejercicioId")
    @JoinColumn(name = "ejercicio_id")
    private Ejercicio ejercicio;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("estudioId")
    @JoinColumn(name = "estudio_id")
    private EstudioCientifico estudio;

    @Column(name = "nota_aplicacion", length = 1000)
    private String notaAplicacion;

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class EjercicioEstudioId implements Serializable {
        private Long ejercicioId;
        private Long estudioId;
    }
}
