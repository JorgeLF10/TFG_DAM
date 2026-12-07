package com.tfg.truefit.backend.BOImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.EjercicioBO;
import com.tfg.truefit.backend.dao.EjercicioDAO;
import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.EjercicioMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EjercicioBOImpl implements EjercicioBO {

    private final EjercicioDAO ejercicioDAO;
    private final EjercicioMapper ejercicioMapper;

    @Override
    public List<EjercicioDTO> listar() {
        return ejercicioDAO.findAllByOrderByNombreAsc().stream().map(ejercicioMapper::toDTO).toList();
    }

    @Override
    public EjercicioDTO obtener(Long id) {
        return ejercicioDAO.findById(id)
                .map(ejercicioMapper::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Ejercicio no encontrado: " + id));
    }
}
