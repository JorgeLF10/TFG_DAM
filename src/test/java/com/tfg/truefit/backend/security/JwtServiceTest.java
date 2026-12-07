package com.tfg.truefit.backend.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.charset.StandardCharsets;
import java.time.Duration;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import com.tfg.truefit.backend.entity.Usuario;
import com.tfg.truefit.backend.enums.Rol;

class JwtServiceTest {

    private SecretKey clave;
    private JwtService jwtService;
    private JwtDecoder decoder;

    @BeforeEach
    void preparar() {
        clave = new SecretKeySpec("0123456789abcdef0123456789abcdef".getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        jwtService = new JwtService(new NimbusJwtEncoder(new ImmutableSecret<>(clave)), 72);
        decoder = NimbusJwtDecoder.withSecretKey(clave).macAlgorithm(MacAlgorithm.HS256).build();
    }

    @Test
    void elTokenLlevaIdEmailYRol() {
        Usuario admin = usuario(7L, "admin@test.com", Rol.ADMIN);

        Jwt jwt = decoder.decode(jwtService.generar(admin));

        assertThat(jwt.getSubject()).isEqualTo("7");
        assertThat(jwt.getClaimAsString("email")).isEqualTo("admin@test.com");
        assertThat(jwt.getClaimAsString("rol")).isEqualTo("ADMIN");
    }

    @Test
    void unUsuarioNormalLlevaRolUsuario() {
        Jwt jwt = decoder.decode(jwtService.generar(usuario(8L, "ana@test.com", Rol.USUARIO)));

        assertThat(jwt.getClaimAsString("rol")).isEqualTo("USUARIO");
    }

    @Test
    void elTokenCaducaALas72Horas() {
        Jwt jwt = decoder.decode(jwtService.generar(usuario(1L, "ana@test.com", Rol.USUARIO)));

        assertThat(Duration.between(jwt.getIssuedAt(), jwt.getExpiresAt()).toHours()).isEqualTo(72);
    }

    @Test
    void unaClaveDistintaNoValidaElToken() {
        String token = jwtService.generar(usuario(1L, "ana@test.com", Rol.USUARIO));
        SecretKey otraClave = new SecretKeySpec("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz".getBytes(StandardCharsets.UTF_8),
                "HmacSHA256");
        JwtDecoder otro = NimbusJwtDecoder.withSecretKey(otraClave).macAlgorithm(MacAlgorithm.HS256).build();

        assertThatThrownBy(() -> otro.decode(token)).isInstanceOf(JwtException.class);
    }

    private Usuario usuario(Long id, String email, Rol rol) {
        Usuario u = new Usuario();
        u.setId(id);
        u.setEmail(email);
        u.setRol(rol);
        return u;
    }
}