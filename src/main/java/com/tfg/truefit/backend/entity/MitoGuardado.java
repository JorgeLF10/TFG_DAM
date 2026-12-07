package com.tfg.truefit.backend.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "mito_guardado")
@Getter
@Setter
@NoArgsConstructor
public class MitoGuardado {

    @EmbeddedId
    private MitoGuardadoId id = new MitoGuardadoId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("usuarioId")
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("mitoId")
    @JoinColumn(name = "mito_id")
    private Mito mito;

    @Column(nullable = false)
    private LocalDate fecha;

    @PrePersist
    void antesDeGuardar() {
        if (fecha == null) {
            fecha = LocalDate.now();
        }
    }

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class MitoGuardadoId implements Serializable {
        private Long usuarioId;
        private Long mitoId;
    }
}
