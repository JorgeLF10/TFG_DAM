package com.tfg.truefit.backend.BOImpl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.MitoBO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.MitoMapper;
import com.tfg.truefit.backend.util.TextoUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MitoBOImpl implements MitoBO {

    private final MitoDAO mitoDAO;
    private final MitoMapper mitoMapper;

    @Override
    public List<MitoDTO> listar() {
        return mitoDAO.findAllByOrderByFechaRevisionDesc().stream().map(mitoMapper::toDTO).toList();
    }

    @Override
    public MitoDTO obtener(Long id) {
        return mitoDAO.findById(id)
                .map(mitoMapper::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Mito no encontrado: " + id));
    }

    @Override
    public List<MitoDTO> buscar(String texto) {
        List<String> terminos = Arrays.stream(TextoUtil.normalizar(texto).split("\\s+"))
                .filter(t -> !t.isBlank())
                .toList();
        if (terminos.isEmpty()) {
            return List.of();
        }

        return mitoDAO.findAllByOrderByFechaRevisionDesc().stream()
                .filter(m -> {
                    String contenido = TextoUtil.normalizar(
                            m.getPregunta() + " " + m.getResumen() + " " + m.getCategoria());
                    return terminos.stream().allMatch(contenido::contains);
                })
                .map(mitoMapper::toDTO)
                .toList();
    }

    @Override
    public List<MitoDTO> listarPorCategoria(String categoria) {
        return mitoDAO.findByCategoriaIgnoreCaseOrderByFechaRevisionDesc(categoria)
                .stream().map(mitoMapper::toDTO).toList();
    }

    @Override
    public List<String> categorias() {
        return mitoDAO.findCategorias();
    }
}