package com.tfg.truefit.backend.BOImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.EstudioBO;
import com.tfg.truefit.backend.dao.EstudioCientificoDAO;
import com.tfg.truefit.backend.DTO.EstudioDTO;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.EstudioMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EstudioBOImpl implements EstudioBO {

    private final EstudioCientificoDAO estudioDAO;
    private final EstudioMapper estudioMapper;

    @Override
    public List<EstudioDTO> listar() {
        return estudioDAO.findAllByOrderByAñoDesc().stream().map(estudioMapper::toDTO).toList();
    }

    @Override
    public EstudioDTO obtener(Long id) {
        return estudioDAO.findById(id)
                .map(estudioMapper::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Estudio no encontrado: " + id));
    }
}