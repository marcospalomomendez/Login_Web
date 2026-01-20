package com.LoginMarcos.Login_Web.service;

import com.LoginMarcos.Login_Web.model.Usuario;
import com.LoginMarcos.Login_Web.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario obtenerUsuarioActual() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication == null || !authentication.isAuthenticated()) {
                System.out.println("No hay autenticación activa");
                return null;
            }

            String username = authentication.getName();
            System.out.println("Buscando usuario: " + username);

            return usuarioRepository.findByUsername(username)
                    .orElseThrow(() -> {
                        System.out.println("Usuario no encontrado en BD: " + username);
                        return new RuntimeException("Usuario no encontrado: " + username);
                    });
        } catch (Exception e) {
            System.out.println("Error en obtenerUsuarioActual: " + e.getMessage());
            return null;
        }
    }
    public List<Usuario> obtenerTodosUsuarios() {
        try {
            return usuarioRepository.findAll();
        } catch (Exception e) {
            System.out.println("Error al obtener todos los usuarios: " + e.getMessage());
            return List.of(); // Retorna lista vacía en caso de error
        }
    }
    public List<Usuario> obtenerUsuariosActivos() {
        try {
            return usuarioRepository.findByActivoTrue();
        } catch (Exception e) {
            System.out.println("Error al obtener todos los usuarios: " + e.getMessage());
            return List.of(); // Retorna lista vacía en caso de error
        }
    }

    public List<Usuario> obtenerUsuariosInactivos() {
        try {
            return usuarioRepository.findByActivoFalse();
        } catch (Exception e) {
            System.out.println("Error al obtener todos los usuarios: " + e.getMessage());
            return List.of(); // Retorna lista vacía en caso de error
        }
    }

    public long contarAdmins() {
        return usuarioRepository.countByRoles_Nombre("ADMIN");
    }

    public long contarUsuariosNormalesActivos() {
        // Todos los activos con rol USUARIO
        return usuarioRepository.countByActivoTrueAndRoles_Nombre("USUARIO");
    }
}