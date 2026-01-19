package com.LoginMarcos.Login_Web.controller;

import com.LoginMarcos.Login_Web.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UsuarioService usuarioService;

    public AdminController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        try {
            var usuario = usuarioService.obtenerUsuarioActual();
            var todosUsuarios = usuarioService.obtenerTodosUsuarios();
            var usuariosActivos = usuarioService.obtenerUsuariosActivos();
            var usuariosInactivos = usuarioService.obtenerUsuariosInactivos();
            // Contar administradores
            long totalAdmins = todosUsuarios.stream()
                    .filter(u -> u.getRoles().stream()
                            .anyMatch(r -> r.getNombre().equals("ADMIN")))
                    .count();

            model.addAttribute("usuario", usuario);
            model.addAttribute("totalUsuarios", todosUsuarios.size());
            model.addAttribute("usuariosActivos", usuariosActivos);  // Lista completa
            model.addAttribute("usuariosInactivos", usuariosInactivos); // Lista completa
            model.addAttribute("usuarios", todosUsuarios);  // Para la tabla
            model.addAttribute("totalAdmins", totalAdmins);
            model.addAttribute("usuariosNormales", todosUsuarios.size() - totalAdmins);
            return "admin";
        } catch (Exception e) {
            return "redirect:/login";
        }
    }
}