package com.tfg.truefit.backend.restImpl;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.AuthBO;
import com.tfg.truefit.backend.DTO.AuthResponseDTO;
import com.tfg.truefit.backend.DTO.LoginRequestDTO;
import com.tfg.truefit.backend.DTO.RegistroRequestDTO;
import com.tfg.truefit.backend.DTO.UsuarioDTO;
import com.tfg.truefit.backend.rest.AuthRest;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthRestImpl implements AuthRest {

	private final AuthBO authBO;

	@Override
	@ResponseStatus(HttpStatus.CREATED)
	public AuthResponseDTO registro(RegistroRequestDTO peticion) {
		return authBO.registrar(peticion);
	}

	@Override
	public AuthResponseDTO login(LoginRequestDTO peticion) {
		return authBO.login(peticion);
	}

	@io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "bearerAuth")
	@Override
	public UsuarioDTO yo(@AuthenticationPrincipal Jwt jwt) {
		return authBO.obtenerUsuario(Long.valueOf(jwt.getSubject()));
	}
}
