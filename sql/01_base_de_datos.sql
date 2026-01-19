-- =========================================
-- 01_crear_base_datos.sql
-- Sistema de Gestión de Usuarios con Roles
-- =========================================

DROP DATABASE IF EXISTS gestion_usuarios_web;

CREATE DATABASE gestion_usuarios_web
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gestion_usuarios_web;

-- =========================================
-- TABLA: usuarios
-- =========================================
CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          password_hash VARCHAR(255) NOT NULL,
                          activo BOOLEAN NOT NULL DEFAULT TRUE,
                          bloqueado BOOLEAN NOT NULL DEFAULT FALSE,
                          intentos_fallidos INT NOT NULL DEFAULT 0,
                          ultimo_login TIMESTAMP NULL,
                          fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                              ON UPDATE CURRENT_TIMESTAMP,

                          INDEX idx_username (username),
                          INDEX idx_email (email),
                          INDEX idx_activo (activo)
) ENGINE=InnoDB;

-- =========================================
-- TABLA: roles
-- =========================================
CREATE TABLE roles (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       nombre VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;  -- <-- QUITAR LA COMA DESPUÉS DE "UNIQUE"

-- =========================================
-- TABLA: usuario_roles (muchos a muchos)
-- =========================================
CREATE TABLE usuario_roles (
                               usuario_id BIGINT NOT NULL,
                               rol_id BIGINT NOT NULL,
                               PRIMARY KEY (usuario_id, rol_id),
                               FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
                                   ON DELETE CASCADE,
                               FOREIGN KEY (rol_id) REFERENCES roles(id)
                                   ON DELETE CASCADE
) ENGINE=InnoDB;

-- =========================================
-- INSERTAR ROLES
-- =========================================
INSERT INTO roles (nombre) VALUES  -- <-- También quitar "descripcion" ya que no está definida
                                   ('ADMIN'),
                                   ('USUARIO');

-- =========================================
-- INSERTAR USUARIOS
-- Contraseña: password123 (BCrypt strength=12)
-- =========================================
INSERT INTO usuarios (username, email, password_hash, activo) VALUES
                                                                  ('admin', 'admin@empresa.com',
                                                                   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/X4.IZPhFD3F4Wvqay', TRUE),

                                                                  ('usuario1', 'usuario1@empresa.com',
                                                                   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/X4.IZPhFD3F4Wvqay', TRUE),

                                                                  ('usuario2', 'usuario2@empresa.com',
                                                                   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/X4.IZPhFD3F4Wvqay', TRUE),

                                                                  ('inactivo', 'inactivo@empresa.com',
                                                                   '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/X4.IZPhFD3F4Wvqay', FALSE);

-- =========================================
-- ASIGNAR ROLES A USUARIOS
-- =========================================
-- admin → ADMIN
INSERT INTO usuario_roles VALUES (1, 1);

-- usuarios normales → USUARIO
INSERT INTO usuario_roles VALUES (2, 2);
INSERT INTO usuario_roles VALUES (3, 2);
INSERT INTO usuario_roles VALUES (4, 2);

-- =========================================
-- CONSULTAS DE VERIFICACIÓN
-- =========================================

-- Ver usuarios con roles
SELECT u.username, r.nombre AS rol
FROM usuarios u
         JOIN usuario_roles ur ON u.id = ur.usuario_id
         JOIN roles r ON r.id = ur.rol_id;

-- Ver datos de usuarios
SELECT id, username, email, activo, bloqueado, intentos_fallidos, ultimo_login
FROM usuarios;