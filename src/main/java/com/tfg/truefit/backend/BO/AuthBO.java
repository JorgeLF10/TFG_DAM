package com.tfg.truefit.backend.BO;

import com.tfg.truefit.backend.DTO.AuthResponseDTO;
import com.tfg.truefit.backend.DTO.LoginRequestDTO;
import com.tfg.truefit.backend.DTO.RegistroRequestDTO;
import com.tfg.truefit.backend.DTO.UsuarioDTO;

public interface AuthBO {

    AuthResponseDTO registrar(RegistroRequestDTO peticion);

    AuthResponseDTO login(LoginRequestDTO peticion);

    UsuarioDTO obtenerUsuario(Long id);
}