-- ============================================
-- QUERIES ÚTILES PARA VERIFICAR LA BASE DE DATOS
-- ============================================

-- Usar la base de datos
USE apao_db;

-- Ver todas las tablas
SHOW TABLES;

-- Ver estructura de la tabla usuarios
DESCRIBE usuarios;

-- Ver estructura de la tabla eventos
DESCRIBE eventos;

-- Ver estructura de la tabla likes
DESCRIBE likes;

-- Ver estructura de la tabla comentarios
DESCRIBE comentarios;

-- Ver todos los usuarios
SELECT * FROM usuarios;

-- Ver todos los eventos
SELECT * FROM eventos;

-- Ver todos los likes
SELECT * FROM likes;

-- Ver todos los comentarios
SELECT * FROM comentarios;

-- Contar registros por tabla
SELECT 
    'usuarios' AS tabla, COUNT(*) AS total FROM usuarios
UNION ALL
SELECT 
    'eventos' AS tabla, COUNT(*) AS total FROM eventos
UNION ALL
SELECT 
    'likes' AS tabla, COUNT(*) AS total FROM likes
UNION ALL
SELECT 
    'comentarios' AS tabla, COUNT(*) AS total FROM comentarios;

