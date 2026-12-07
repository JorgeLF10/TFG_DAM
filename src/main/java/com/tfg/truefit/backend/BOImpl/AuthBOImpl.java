package com.tfg.truefit.backend.BOImpl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tfg.truefit.backend.BO.AuthBO;
import com.tfg.truefit.backend.DTO.AuthResponseDTO;
import com.tfg.truefit.backend.DTO.LoginRequestDTO;
import com.tfg.truefit.backend.DTO.RegistroRequestDTO;
import com.tfg.truefit.backend.DTO.UsuarioDTO;
import com.tfg.truefit.backend.dao.UsuarioDAO;
import com.tfg.truefit.backend.entity.Usuario;
import com.tfg.truefit.backend.exception.CredencialesInvalidasException;
import com.tfg.truefit.backend.exception.EmailRegistradoException;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.UsuarioMapper;
import com.tfg.truefit.backend.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthBOImpl implements AuthBO {

    private static final String EMAIL_REGEX = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";

    private final UsuarioDAO usuarioDAO;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    @Transactional
    public AuthResponseDTO registrar(RegistroRequestDTO p) {
        String nombre = p.getName() == null ? "" : p.getName().trim();
        String email = normalizar(p.getEmail());
        String password = p.getPassword();

        if (nombre.isEmpty() || nombre.length() > 100) {
            throw new PeticionInvalidaException("El nombre es obligatorio (máximo 100 caracteres)");
        }
        if (!email.matches(EMAIL_REGEX) || email.length() > 255) {
            throw new PeticionInvalidaException("El email no es válido");
        }
        
        if (password == null || password.length() < 8 || password.getBytes().length > 72) {
            throw new PeticionInvalidaException("La contraseña debe tener entre 8 y 72 caracteres");
        }
        if (usuarioDAO.existsByEmail(email)) {
            throw new EmailRegistradoException("Ya existe una cuenta con ese email");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPasswordHash(passwordEncoder.encode(password));

        try {
            usuario = usuarioDAO.saveAndFlush(usuario);
        } catch (DataIntegrityViolationException e) {
            // Dos registros  con el mismo email
            throw new EmailRegistradoException("Ya existe una cuenta con ese email");
        }

        return new AuthResponseDTO(jwtService.generar(usuario), usuarioMapper.toDTO(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDTO login(LoginRequestDTO p) {
        String email = normalizar(p.getEmail());

        Usuario usuario = usuarioDAO.findByEmail(email)
                .orElseThrow(() -> new CredencialesInvalidasException("Email o contraseña incorrectos"));

        if (p.getPassword() == null || !passwordEncoder.matches(p.getPassword(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("Email o contraseña incorrectos");
        }

        return new AuthResponseDTO(jwtService.generar(usuario), usuarioMapper.toDTO(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO obtenerUsuario(Long id) {
        return usuarioDAO.findById(id)
                .map(usuarioMapper::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado: " + id));
    }

    private String normalizar(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }
}
