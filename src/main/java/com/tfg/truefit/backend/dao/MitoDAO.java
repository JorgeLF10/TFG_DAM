package com.tfg.truefit.backend.dao;

import com.tfg.truefit.backend.entity.Mito;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MitoDAO extends JpaRepository<Mito, Long> {

	
	
	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	List<Mito> findAllByOrderByFechaRevisionDesc();
	@Override
	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	Optional<Mito> findById(Long id);

	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	List<Mito> findByPreguntaContainingIgnoreCaseOrResumenContainingIgnoreCase(String pregunta, String resumen);

	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	List<Mito> findByCategoriaIgnoreCaseOrderByFechaRevisionDesc(String categoria);

	@Query("select distinct m.categoria from Mito m order by m.categoria")
	List<String> findCategorias();
}
	


