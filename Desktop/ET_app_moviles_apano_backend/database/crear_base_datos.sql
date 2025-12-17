-- ============================================
-- SCRIPT PARA CREAR BASE DE DATOS APAÑO
-- ============================================
-- Ejecutar este script en MySQL/phpMyAdmin
-- para crear la base de datos y usuario
-- ============================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS apao_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE apao_db;

-- Verificar que la base de datos se creó correctamente
SHOW DATABASES LIKE 'apao_db';

-- Nota: Las tablas se crearán automáticamente
-- cuando Spring Boot inicie gracias a:
-- spring.jpa.hibernate.ddl-auto=update
-- 
-- Las tablas que se crearán son:
-- - usuarios
-- - eventos
-- - likes
-- - comentarios
-- (según las entidades JPA definidas)

