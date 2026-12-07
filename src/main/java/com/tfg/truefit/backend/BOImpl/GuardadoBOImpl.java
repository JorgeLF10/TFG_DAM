package com.tfg.truefit.backend.BOImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.GuardadoBO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.dao.MitoGuardadoDAO;
import com.tfg.truefit.backend.dao.UsuarioDAO;
import com.tfg.truefit.backend.entity.MitoGuardado;
import com.tfg.truefit.backend.entity.MitoGuardado.MitoGuardadoId;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.MitoMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuardadoBOImpl implements GuardadoBO {

    private final MitoGuardadoDAO guardadoDAO;
    private final MitoDAO mitoDAO;
    private final UsuarioDAO usuarioDAO;
    private final MitoMapper mitoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<MitoDTO> listar(Long usuarioId) {
        return guardadoDAO.findByUsuario_IdOrderByFechaDesc(usuarioId).stream()
                .map(g -> mitoMapper.toDTO(g.getMito()))
                .toList();
    }

    @Override
    @Transactional
    public void guardar(Long usuarioId, Long mitoId) {
        MitoGuardadoId id = crearId(usuarioId, mitoId);
        if (guardadoDAO.existsById(id)) {
            return; 
        }
        if (!usuarioDAO.existsById(usuarioId)) {
            throw new RecursoNoEncontradoException("Usuario no encontrado: " + usuarioId);
        }
        if (!mitoDAO.existsById(mitoId)) {
            throw new RecursoNoEncontradoException("Mito no encontrado: " + mitoId);
        }

        MitoGuardado guardado = new MitoGuardado();
        guardado.setId(id);
        guardado.setUsuario(usuarioDAO.getReferenceById(usuarioId));
        guardado.setMito(mitoDAO.getReferenceById(mitoId));
        guardadoDAO.save(guardado);
    }

    @Override
    @Transactional
    public void quitar(Long usuarioId, Long mitoId) {
        MitoGuardadoId id = crearId(usuarioId, mitoId);
        if (guardadoDAO.existsById(id)) {
            guardadoDAO.deleteById(id);
        }
    }

    private MitoGuardadoId crearId(Long usuarioId, Long mitoId) {
        MitoGuardadoId id = new MitoGuardadoId();
        id.setUsuarioId(usuarioId);
        id.setMitoId(mitoId);
        return id;
    }
}
