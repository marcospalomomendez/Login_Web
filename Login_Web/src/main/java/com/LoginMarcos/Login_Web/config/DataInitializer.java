package com.LoginMarcos.Login_Web.config;

import com.LoginMarcos.Login_Web.model.Rol;
import com.LoginMarcos.Login_Web.model.Usuario;
import com.LoginMarcos.Login_Web.repository.RolRepository;
import com.LoginMarcos.Login_Web.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository,
                           RolRepository rolRepository,
                           PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("\n=== INICIALIZANDO BASE DE DATOS ===\n");

        try {
            // 1. Crear roles
            Rol rolAdmin = rolRepository.findByNombre("ADMIN")
                    .orElseGet(() -> {
                        Rol rol = new Rol();
                        rol.setNombre("ADMIN");
                        return rolRepository.save(rol);
                    });
            System.out.println("Rol ADMIN creado/verificado");

            Rol rolUsuario = rolRepository.findByNombre("USUARIO")
                    .orElseGet(() -> {
                        Rol rol = new Rol();
                        rol.setNombre("USUARIO");
                        return rolRepository.save(rol);
                    });
            System.out.println("Rol USUARIO creado/verificado");

            // 2. Crear usuario ADMIN
            if (usuarioRepository.findByUsername("admin1").isEmpty()) {
                String passwordAdmin = "admin123";
                Usuario admin = new Usuario();
                admin.setUsername("admin1");
                admin.setEmail("admin1@empresa.com");
                admin.setPasswordHash(passwordEncoder.encode(passwordAdmin));
                admin.setActivo(true);
                admin.setBloqueado(false);

                Set<Rol> rolesAdmin = new HashSet<>();
                rolesAdmin.add(rolAdmin);
                admin.setRoles(rolesAdmin);

                usuarioRepository.save(admin);
                System.out.println("Usuario ADMIN creado");
                System.out.println("   Usuario: admin1");
                System.out.println("   Contraseña: " + passwordAdmin);
            } else {
                System.out.println("Usuario ADMIN ya existe");
            }

            // 3. Crear usuario normal
            if (usuarioRepository.findByUsername("usuario").isEmpty()) {
                String passwordUser = "user123user123";
                Usuario usuario = new Usuario();
                usuario.setUsername("usuario");
                usuario.setEmail("usuario@empresa.com");
                usuario.setPasswordHash(passwordEncoder.encode(passwordUser));
                usuario.setActivo(true);
                usuario.setBloqueado(false);

                Set<Rol> rolesUser = new HashSet<>();
                rolesUser.add(rolUsuario);
                usuario.setRoles(rolesUser);

                usuarioRepository.save(usuario);
                System.out.println("Usuario NORMAL creado");
                System.out.println("   Usuario: usuario");
                System.out.println("   Contraseña: " + passwordUser);
            } else {
                System.out.println("Usuario NORMAL ya existe");
            }

            // 4. Mostrar estadísticas
            System.out.println("\n=== ESTADÍSTICAS ===");
            System.out.println("Total usuarios: " + usuarioRepository.count());
            System.out.println("Total roles: " + rolRepository.count());
            System.out.println("=========================\n");

        } catch (Exception e) {
            System.err.println("Error durante la inicialización: " + e.getMessage());
            e.printStackTrace();
        }
    }
}