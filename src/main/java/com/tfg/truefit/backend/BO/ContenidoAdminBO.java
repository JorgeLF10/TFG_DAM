package com.tfg.truefit.backend.BO;

import com.tfg.truefit.backend.DTO.EjercicioDTO;
import com.tfg.truefit.backend.DTO.EjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.DTO.MitoRequestDTO;

public interface ContenidoAdminBO {

    MitoDTO crearMito(MitoRequestDTO peticion);

    MitoDTO actualizarMito(Long id, MitoRequestDTO peticion);

    void borrarMito(Long id);

    EjercicioDTO crearEjercicio(EjercicioRequestDTO peticion);

    EjercicioDTO actualizarEjercicio(Long id, EjercicioRequestDTO peticion);

    void borrarEjercicio(Long id);
}
