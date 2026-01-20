package com.LoginMarcos.Login_Web.repository;

import com.LoginMarcos.Login_Web.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByEmail(String email);

    @Query("SELECT u FROM Usuario u JOIN u.roles r WHERE r.nombre = :rolNombre")
    List<Usuario> findByRolNombre(@Param("rolNombre") String rolNombre);

    List<Usuario> findByActivoTrue();

    List<Usuario> findByActivoFalse();

    // Total de administradores (activos o no)
    long countByRoles_Nombre(String nombreRol);

    // Usuarios normales activos (sin rol ADMIN)
    long countByActivoTrueAndRoles_Nombre(String nombreRol);
}