package com.tfg.truefit.backend.entity;

import com.tfg.truefit.backend.enums.Resultado;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "mito_estudio")
@Getter
@Setter
@NoArgsConstructor
public class MitoEstudio {

    @EmbeddedId
    private MitoEstudioId id = new MitoEstudioId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("mitoId")
    @JoinColumn(name = "mito_id")
    private Mito mito;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("estudioId")
    @JoinColumn(name = "estudio_id")
    private EstudioCientifico estudio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Resultado resultado = Resultado.NEUTRAL;

    @Column(length = 1000)
    private String nota;

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class MitoEstudioId implements Serializable {
        private Long mitoId;
        private Long estudioId;
    }
}
