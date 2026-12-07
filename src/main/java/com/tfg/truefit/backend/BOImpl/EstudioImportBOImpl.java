package com.tfg.truefit.backend.BOImpl;

import org.springframework.stereotype.Service;

import com.tfg.truefit.backend.BO.EstudioImportBO;
import com.tfg.truefit.backend.client.CrossrefClient;
import com.tfg.truefit.backend.client.MetadatosEstudio;
import com.tfg.truefit.backend.dao.EstudioCientificoDAO;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudioImportBOImpl implements EstudioImportBO {

    private final CrossrefClient crossref;
    private final EstudioCientificoDAO estudioDAO;

    @Override
    public EstudioCientifico importarPorDoi(String doi, String resumen) {
        String limpio = normalizar(doi);
        if (limpio.isEmpty()) {
            throw new PeticionInvalidaException("El DOI es obligatorio");
        }

        return estudioDAO.findByDoiIgnoreCase(limpio).orElseGet(() -> {
            MetadatosEstudio m = crossref.buscarPorDoi(limpio);
            EstudioCientifico e = new EstudioCientifico();
            e.setTitulo(m.getTitulo());
            e.setAutores(m.getAutores());
            e.setAño(m.getAño());
            e.setRevista(m.getRevista());
            e.setDoi(limpio);
            e.setUrl("https://doi.org/" + limpio);
            e.setResumen(resumen);
            return estudioDAO.save(e);
        });
    }

    private String normalizar(String doi) {
        if (doi == null) {
            return "";
        }
        return doi.trim().toLowerCase()
                .replaceFirst("^https?://(dx\\.)?doi\\.org/", "")
                .replaceFirst("^doi:\\s*", "");
    }
}
