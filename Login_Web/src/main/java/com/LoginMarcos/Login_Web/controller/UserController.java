package com.LoginMarcos.Login_Web.controller;

import com.LoginMarcos.Login_Web.model.Usuario;
import com.LoginMarcos.Login_Web.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UsuarioService usuarioService;

    public UserController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        try {
            // Obtener el usuario actual
            Usuario usuario = usuarioService.obtenerUsuarioActual();

            // Verificar que se obtuvo el usuario
            if (usuario == null) {
                System.out.println("ERROR: No se pudo obtener el usuario actual");
                return "redirect:/login";
            }

            System.out.println("Usuario encontrado: " + usuario.getUsername());
            System.out.println("Roles: " + usuario.getRoles().size());

            // Pasar el usuario al modelo
            model.addAttribute("usuario", usuario);

            return "user";
        } catch (Exception e) {
            System.out.println("Error en UserController: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/login";
        }
    }
}