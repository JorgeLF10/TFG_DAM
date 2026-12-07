package com.tfg.truefit.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ejercicio")
@Getter
@Setter
@NoArgsConstructor
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String nombre;

    @Column(length = 2000)
    private String descripcion;

    @Column(name = "grupo_muscular", length = 100)
    private String grupoMuscular;

    @OneToMany(mappedBy = "ejercicio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EjercicioEstudio> estudios = new ArrayList<>();

    public void addEstudio(EstudioCientifico estudio, String notaAplicacion) {
        EjercicioEstudio relacion = new EjercicioEstudio();
        relacion.setEjercicio(this);
        relacion.setEstudio(estudio);
        relacion.setNotaAplicacion(notaAplicacion);
        estudios.add(relacion);
    }
}
