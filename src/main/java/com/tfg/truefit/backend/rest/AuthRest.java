package com.tfg.truefit.backend.rest;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tfg.truefit.backend.DTO.AuthResponseDTO;
import com.tfg.truefit.backend.DTO.LoginRequestDTO;
import com.tfg.truefit.backend.DTO.RegistroRequestDTO;
import com.tfg.truefit.backend.DTO.UsuarioDTO;

public interface AuthRest {

    @PostMapping("/api/auth/registro")
    AuthResponseDTO registro(@RequestBody RegistroRequestDTO peticion);

    @PostMapping("/api/auth/login")
    AuthResponseDTO login(@RequestBody LoginRequestDTO peticion);

    @GetMapping("/api/auth/yo")
    UsuarioDTO yo(Jwt jwt);
}
