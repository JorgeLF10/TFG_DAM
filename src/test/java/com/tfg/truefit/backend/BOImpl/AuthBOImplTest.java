package com.tfg.truefit.backend.BOImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.tfg.truefit.backend.DTO.AuthResponseDTO;
import com.tfg.truefit.backend.DTO.LoginRequestDTO;
import com.tfg.truefit.backend.DTO.RegistroRequestDTO;
import com.tfg.truefit.backend.dao.UsuarioDAO;
import com.tfg.truefit.backend.entity.Usuario;
import com.tfg.truefit.backend.exception.CredencialesInvalidasException;
import com.tfg.truefit.backend.exception.EmailRegistradoException;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;
import com.tfg.truefit.backend.mapper.UsuarioMapper;
import com.tfg.truefit.backend.security.JwtService;

@ExtendWith(MockitoExtension.class)
class AuthBOImplTest {

    @Mock
    private UsuarioDAO usuarioDAO;

    @Mock
    private UsuarioMapper usuarioMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthBOImpl authBO;

    // ---------- Registro ----------

    @Test
    void registroRechazaEmailInvalido() {
        assertThatThrownBy(() -> authBO.registrar(registro("Ana", "esto-no-es-un-email", "12345678")))
                .isInstanceOf(PeticionInvalidaException.class)
                .hasMessageContaining("email");
    }

    @Test
    void registroRechazaContrasenaCorta() {
        assertThatThrownBy(() -> authBO.registrar(registro("Ana", "ana@test.com", "1234567")))
                .isInstanceOf(PeticionInvalidaException.class)
                .hasMessageContaining("contraseña");
    }

    @Test
    void registroRechazaNombreVacio() {
        assertThatThrownBy(() -> authBO.registrar(registro("   ", "ana@test.com", "12345678")))
                .isInstanceOf(PeticionInvalidaException.class)
                .hasMessageContaining("nombre");
    }

    @Test
    void registroRechazaEmailYaRegistrado() {
        when(usuarioDAO.existsByEmail("ana@test.com")).thenReturn(true);

        assertThatThrownBy(() -> authBO.registrar(registro("Ana", "ana@test.com", "12345678")))
                .isInstanceOf(EmailRegistradoException.class);
    }

    @Test
    void registroCorrectoNormalizaEmailYCifraLaContrasena() {
        when(usuarioDAO.existsByEmail("ana@test.com")).thenReturn(false);
        when(passwordEncoder.encode("12345678")).thenReturn("HASH");
        when(usuarioDAO.saveAndFlush(any(Usuario.class))).thenAnswer(i -> i.getArgument(0));
        when(jwtService.generar(any(Usuario.class))).thenReturn("TOKEN");

        AuthResponseDTO respuesta = authBO.registrar(registro("  Ana ", "  ANA@Test.com ", "12345678"));

        assertThat(respuesta.getToken()).isEqualTo("TOKEN");

        ArgumentCaptor<Usuario> guardado = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioDAO).saveAndFlush(guardado.capture());
        assertThat(guardado.getValue().getEmail()).isEqualTo("ana@test.com");
        assertThat(guardado.getValue().getNombre()).isEqualTo("Ana");
        assertThat(guardado.getValue().getPasswordHash()).isEqualTo("HASH");
    }

    // ---------- Login ----------

    @Test
    void loginFallaSiElUsuarioNoExiste() {
        when(usuarioDAO.findByEmail("nadie@test.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authBO.login(login("nadie@test.com", "12345678")))
                .isInstanceOf(CredencialesInvalidasException.class);
    }

    @Test
    void loginFallaConContrasenaIncorrecta() {
        Usuario usuario = usuarioConHash("HASH");
        when(usuarioDAO.findByEmail("ana@test.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("mala", "HASH")).thenReturn(false);

        assertThatThrownBy(() -> authBO.login(login("ana@test.com", "mala")))
                .isInstanceOf(CredencialesInvalidasException.class);
    }

    @Test
    void loginCorrectoDevuelveToken() {
        Usuario usuario = usuarioConHash("HASH");
        when(usuarioDAO.findByEmail("ana@test.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("12345678", "HASH")).thenReturn(true);
        when(jwtService.generar(usuario)).thenReturn("TOKEN");

        AuthResponseDTO respuesta = authBO.login(login("ANA@test.com", "12345678"));

        assertThat(respuesta.getToken()).isEqualTo("TOKEN");
    }

    // ---------- Utilidades ----------

    private RegistroRequestDTO registro(String nombre, String email, String password) {
        RegistroRequestDTO p = new RegistroRequestDTO();
        p.setName(nombre);
        p.setEmail(email);
        p.setPassword(password);
        return p;
    }

    private LoginRequestDTO login(String email, String password) {
        LoginRequestDTO p = new LoginRequestDTO();
        p.setEmail(email);
        p.setPassword(password);
        return p;
    }

    private Usuario usuarioConHash(String hash) {
        Usuario u = new Usuario();
        u.setEmail("ana@test.com");
        u.setNombre("Ana");
        u.setPasswordHash(hash);
        return u;
    }
}