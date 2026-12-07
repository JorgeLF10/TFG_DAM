package com.tfg.truefit.backend.restImpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tfg.truefit.backend.BO.GuardadoBO;
import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.rest.GuardadoRest;

import lombok.RequiredArgsConstructor;

@io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "bearerAuth")
@RestController
@RequiredArgsConstructor
public class GuardadoRestImpl implements GuardadoRest {

	private final GuardadoBO guardadoBO;

	@Override
	public List<MitoDTO> listar(@AuthenticationPrincipal Jwt jwt) {
		return guardadoBO.listar(usuarioId(jwt));
	}

	@Override
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void guardar(Long mitoId, @AuthenticationPrincipal Jwt jwt) {
		guardadoBO.guardar(usuarioId(jwt), mitoId);
	}

	@Override
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void quitar(Long mitoId, @AuthenticationPrincipal Jwt jwt) {
		guardadoBO.quitar(usuarioId(jwt), mitoId);
	}

	private Long usuarioId(Jwt jwt) {
		return Long.valueOf(jwt.getSubject());
	}
}