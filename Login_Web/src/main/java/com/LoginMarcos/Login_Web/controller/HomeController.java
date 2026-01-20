package com.LoginMarcos.Login_Web.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String homeRedirect(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }

        System.out.println("=== HomeController - Redirigiendo usuario ===");
        System.out.println("Usuario: " + authentication.getName());
        System.out.println("Roles: " + authentication.getAuthorities());

        // Verificar ROLES específicamente
        boolean isAdmin = false;
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
            System.out.println("Authority: " + role);

            if (role.equals("ROLE_ADMIN")) {
                isAdmin = true;
                break;
            }
        }

        if (isAdmin) {
            System.out.println("Redirigiendo ADMIN a /admin/dashboard");
            return "redirect:/admin/dashboard";
        } else {
            System.out.println("Redirigiendo USUARIO a /user/dashboard");
            return "redirect:/user/dashboard";
        }
    }
}