package com.tfg.truefit.backend.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tfg.truefit.backend.entity.EstudioCientifico;

public interface EstudioCientificoDAO extends JpaRepository<EstudioCientifico, Long> {

    List<EstudioCientifico> findAllByOrderByAñoDesc();

    Optional<EstudioCientifico> findByDoiIgnoreCase(String doi);
}