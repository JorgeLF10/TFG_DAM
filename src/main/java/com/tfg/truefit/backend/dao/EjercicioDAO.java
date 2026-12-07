package com.tfg.truefit.backend.dao;

import com.tfg.truefit.backend.entity.Ejercicio;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EjercicioDAO extends JpaRepository<Ejercicio, Long> {

	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	List<Ejercicio> findAllByOrderByNombreAsc();

	@Override
	@EntityGraph(attributePaths = {"estudios", "estudios.estudio"})
	Optional<Ejercicio> findById(Long id);

	boolean existsByNombreIgnoreCase(String nombre);

	boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);

	
	@Modifying(flushAutomatically = true, clearAutomatically = true)
	@Query(value = "delete from mito_ejercicio where ejercicio_id = :id", nativeQuery = true)
	void desvincularDeMitos(@Param("id") Long id);
}