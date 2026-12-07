package com.tfg.truefit.backend.dao;

import com.tfg.truefit.backend.entity.MitoGuardado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MitoGuardadoDAO extends JpaRepository<MitoGuardado, MitoGuardado.MitoGuardadoId> {

    @EntityGraph(attributePaths = "mito")
    List<MitoGuardado> findByUsuario_IdOrderByFechaDesc(Long usuarioId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from MitoGuardado g where g.mito.id = :mitoId")
    void borrarPorMito(@Param("mitoId") Long mitoId);
}