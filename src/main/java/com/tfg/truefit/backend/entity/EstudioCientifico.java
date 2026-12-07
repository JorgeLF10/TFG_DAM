package com.tfg.truefit.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "estudio_cientifico")
@Getter
@Setter
@NoArgsConstructor
public class EstudioCientifico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String titulo;

    @Column(nullable = false, length = 1000)
    private String autores;

    @Column(nullable = false)
    private Integer año;

    private String revista;

    @Column(unique = true)
    private String doi;

    @Column(length = 1000)
    private String url;

    @Column(length = 2000)
    private String resumen;
}