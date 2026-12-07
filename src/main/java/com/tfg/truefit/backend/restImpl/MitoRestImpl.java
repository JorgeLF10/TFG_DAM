package com.tfg.truefit.backend.restImpl;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.MitoBO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.rest.MitoRest;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MitoRestImpl implements MitoRest {

    private final MitoBO mitoBO;

    @Override
    public List<MitoDTO> listar(String search, String category) {
        if (search != null && !search.isBlank()) {
            return mitoBO.buscar(search.trim());
        }
        if (category != null && !category.isBlank()) {
            return mitoBO.listarPorCategoria(category.trim());
        }
        return mitoBO.listar();
    }

    @Override
    public MitoDTO obtener(Long id) {
        return mitoBO.obtener(id);
    }

    @Override
    public List<String> categorias() {
        return mitoBO.categorias();
    }
}
