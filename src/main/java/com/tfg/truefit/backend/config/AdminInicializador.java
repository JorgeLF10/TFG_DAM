package com.tfg.truefit.backend.config;

import com.tfg.truefit.backend.dao.UsuarioDAO;
import com.tfg.truefit.backend.entity.Usuario;
import com.tfg.truefit.backend.enums.Rol;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInicializador implements ApplicationRunner {

    private final UsuarioDAO usuarioDAO;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(ApplicationArguments args) {
        if (adminEmail.isBlank()) {
            return;
        }
        String email = adminEmail.trim().toLowerCase();

        usuarioDAO.findByEmail(email).ifPresentOrElse(
                u -> {
                    if (u.getRol() != Rol.ADMIN) {
                        u.setRol(Rol.ADMIN);
                        usuarioDAO.save(u);
                        log.info("Usuario {} promovido a ADMIN", email);
                    }
                },
                () -> {
                    if (adminPassword.length() < 8) {
                        log.warn("app.admin.password debe tener al menos 8 caracteres: no se crea el administrador");
                        return;
                    }
                    Usuario admin = new Usuario();
                    admin.setNombre("Administrador");
                    admin.setEmail(email);
                    admin.setPasswordHash(passwordEncoder.encode(adminPassword));
                    admin.setRol(Rol.ADMIN);
                    usuarioDAO.save(admin);
                    log.info("Administrador {} creado", email);
                });
    }
}
