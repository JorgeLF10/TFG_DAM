package com.tfg.truefit.backend.BOImpl;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.ContenidoAdminBO;
import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.DTO.EjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.EstudioEjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.EstudioMitoRequestDTO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.DTO.MitoRequestDTO;
import com.tfg.truefit.backend.dao.EjercicioDAO;
import com.tfg.truefit.backend.dao.EstudioCientificoDAO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.dao.MitoGuardadoDAO;
import com.tfg.truefit.backend.entity.Ejercicio;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.entity.Mito;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.EjercicioMapper;
import com.tfg.truefit.backend.mapper.MitoMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContenidoAdminBOImpl implements ContenidoAdminBO {

    private static final int MAX_NOTA = 1000;

    private final MitoDAO mitoDAO;
    private final EjercicioDAO ejercicioDAO;
    private final EstudioCientificoDAO estudioDAO;
    private final MitoGuardadoDAO mitoGuardadoDAO;
    private final MitoMapper mitoMapper;
    private final EjercicioMapper ejercicioMapper;

    // ---------------- Mitos ----------------

    @Override
    @Transactional
    public MitoDTO crearMito(MitoRequestDTO p) {
        Mito mito = new Mito();
        aplicarMito(mito, p);
        return mitoMapper.toDTO(mitoDAO.save(mito));
    }

    @Override
    @Transactional
    public MitoDTO actualizarMito(Long id, MitoRequestDTO p) {
        Mito mito = mitoDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Mito no encontrado: " + id));

        // Se vacían los estudios y se confirma el borrado antes de volver a añadirlos
        mito.getEstudios().clear();
        mitoDAO.flush();

        aplicarMito(mito, p);
        return mitoMapper.toDTO(mitoDAO.save(mito));
    }

    @Override
    @Transactional
    public void borrarMito(Long id) {
        if (!mitoDAO.existsById(id)) {
            throw new RecursoNoEncontradoException("Mito no encontrado: " + id);
        }
        // Los usuarios que lo tenían guardado dejan de tenerlo
        mitoGuardadoDAO.borrarPorMito(id);
        mitoDAO.findById(id).ifPresent(mitoDAO::delete);
    }

    private void aplicarMito(Mito mito, MitoRequestDTO p) {
        String pregunta = obligatorio(p.getQuestion(), "La pregunta", 500);
        String resumen = obligatorio(p.getSummary(), "El resumen", 2000);
        String categoria = obligatorio(p.getCategory(), "La categoría", 255);

        if (p.getVerdict() == null) {
            throw new PeticionInvalidaException("El veredicto es obligatorio");
        }
        if (p.getEvidence() == null) {
            throw new PeticionInvalidaException("El nivel de evidencia es obligatorio");
        }
        if (p.getStudies() == null || p.getStudies().isEmpty()) {
            throw new PeticionInvalidaException("Un mito necesita al menos un estudio");
        }

        mito.setPregunta(pregunta);
        mito.setVeredicto(p.getVerdict());
        mito.setEvidencia(p.getEvidence());
        mito.setResumen(resumen);
        mito.setCategoria(categoria);
        mito.setFechaRevision(LocalDate.now());

        Set<Long> vistos = new HashSet<>();
        for (EstudioMitoRequestDTO e : p.getStudies()) {
            if (e.getStudyId() == null || e.getResult() == null) {
                throw new PeticionInvalidaException("Cada estudio necesita studyId y result");
            }
            if (!vistos.add(e.getStudyId())) {
                throw new PeticionInvalidaException("El estudio " + e.getStudyId() + " está repetido");
            }
            EstudioCientifico estudio = buscarEstudio(e.getStudyId());
            mito.addEstudio(estudio, e.getResult(), opcional(e.getNote(), "La nota", MAX_NOTA));
        }
    }

    // ---------------- Ejercicios ----------------

    @Override
    @Transactional
    public EjercicioDTO crearEjercicio(EjercicioRequestDTO p) {
        String nombre = obligatorio(p.getName(), "El nombre", 150);
        if (ejercicioDAO.existsByNombreIgnoreCase(nombre)) {
            throw new PeticionInvalidaException("Ya existe un ejercicio con ese nombre");
        }

        Ejercicio ejercicio = new Ejercicio();
        aplicarEjercicio(ejercicio, nombre, p);
        return guardarEjercicio(ejercicio);
    }

    @Override
    @Transactional
    public EjercicioDTO actualizarEjercicio(Long id, EjercicioRequestDTO p) {
        Ejercicio ejercicio = ejercicioDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Ejercicio no encontrado: " + id));

        String nombre = obligatorio(p.getName(), "El nombre", 150);
        if (ejercicioDAO.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {
            throw new PeticionInvalidaException("Ya existe un ejercicio con ese nombre");
        }

        // Se vacían los estudios y se confirma el borrado antes de volver a añadirlos
        ejercicio.getEstudios().clear();
        ejercicioDAO.flush();

        aplicarEjercicio(ejercicio, nombre, p);
        return guardarEjercicio(ejercicio);
    }

    @Override
    @Transactional
    public void borrarEjercicio(Long id) {
        if (!ejercicioDAO.existsById(id)) {
            throw new RecursoNoEncontradoException("Ejercicio no encontrado: " + id);
        }
        // Los mitos que lo enlazaban dejan de hacerlo
        ejercicioDAO.desvincularDeMitos(id);
        ejercicioDAO.findById(id).ifPresent(ejercicioDAO::delete);
    }

    private void aplicarEjercicio(Ejercicio ejercicio, String nombre, EjercicioRequestDTO p) {
        ejercicio.setNombre(nombre);
        ejercicio.setDescripcion(opcional(p.getDescription(), "La descripción", 2000));
        ejercicio.setGrupoMuscular(opcional(p.getMuscleGroup(), "El grupo muscular", 100));

        if (p.getStudies() != null) {
            Set<Long> vistos = new HashSet<>();
            for (EstudioEjercicioRequestDTO e : p.getStudies()) {
                if (e.getStudyId() == null) {
                    throw new PeticionInvalidaException("Cada estudio necesita studyId");
                }
                if (!vistos.add(e.getStudyId())) {
                    throw new PeticionInvalidaException("El estudio " + e.getStudyId() + " está repetido");
                }
                EstudioCientifico estudio = buscarEstudio(e.getStudyId());
                ejercicio.addEstudio(estudio, opcional(e.getApplicationNote(), "La nota de aplicación", MAX_NOTA));
            }
        }
    }

    private EjercicioDTO guardarEjercicio(Ejercicio ejercicio) {
        try {
            return ejercicioMapper.toDTO(ejercicioDAO.saveAndFlush(ejercicio));
        } catch (DataIntegrityViolationException ex) {
            // Dos peticiones a la vez con el mismo nombre
            throw new PeticionInvalidaException("Ya existe un ejercicio con ese nombre");
        }
    }

    // ---------------- Utilidades ----------------

    private EstudioCientifico buscarEstudio(Long id) {
        return estudioDAO.findById(id)
                .orElseThrow(() -> new PeticionInvalidaException("No existe el estudio con id " + id));
    }

    private String obligatorio(String valor, String campo, int max) {
        String limpio = valor == null ? "" : valor.trim();
        if (limpio.isEmpty()) {
            throw new PeticionInvalidaException(campo + " es obligatorio");
        }
        if (limpio.length() > max) {
            throw new PeticionInvalidaException(campo + " no puede superar los " + max + " caracteres");
        }
        return limpio;
    }

    private String opcional(String valor, String campo, int max) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        String limpio = valor.trim();
        if (limpio.length() > max) {
            throw new PeticionInvalidaException(campo + " no puede superar los " + max + " caracteres");
        }
        return limpio;
    }
}