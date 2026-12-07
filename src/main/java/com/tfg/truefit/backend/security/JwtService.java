package com.tfg.truefit.backend.security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.tfg.truefit.backend.entity.Usuario;

@Service
public class JwtService {

	private final JwtEncoder encoder;
	private final long horasValidez;

	public JwtService(JwtEncoder encoder, @Value("${app.jwt.horas-validez}") long horasValidez) {
		this.encoder = encoder;
		this.horasValidez = horasValidez;
	}

	public String generar(Usuario usuario) {
		Instant ahora = Instant.now();
		JwtClaimsSet claims = JwtClaimsSet.builder().issuer("truefit").issuedAt(ahora)
				.expiresAt(ahora.plus(horasValidez, ChronoUnit.HOURS)).subject(String.valueOf(usuario.getId()))
				.claim("email", usuario.getEmail()).claim("rol", usuario.getRol().name()).build();
		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		return encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}
}
