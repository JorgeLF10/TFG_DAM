package com.tfg.truefit.backend.entity;

import com.tfg.truefit.backend.enums.Evidencia;
import com.tfg.truefit.backend.enums.Resultado;
import com.tfg.truefit.backend.enums.Veredicto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mito")
@Getter
@Setter
@NoArgsConstructor
public class Mito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String pregunta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Veredicto veredicto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Evidencia evidencia;

    @Column(nullable = false, length = 2000)
    private String resumen;

    @Column(nullable = false)
    private String categoria;

    @Column(name = "fecha_revision")
    private LocalDate fechaRevision;

    @OneToMany(mappedBy = "mito", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MitoEstudio> estudios = new ArrayList<>();

    
    @ManyToMany
    @JoinTable(
            name = "mito_ejercicio",
            joinColumns = @JoinColumn(name = "mito_id"),
            inverseJoinColumns = @JoinColumn(name = "ejercicio_id"))
    private List<Ejercicio> ejercicios = new ArrayList<>();

    public void addEstudio(EstudioCientifico estudio, Resultado resultado, String nota) {
        MitoEstudio relacion = new MitoEstudio();
        relacion.setMito(this);
        relacion.setEstudio(estudio);
        relacion.setResultado(resultado);
        relacion.setNota(nota);
        estudios.add(relacion);
    }
}