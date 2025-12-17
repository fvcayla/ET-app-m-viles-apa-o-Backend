# 🚀 Apaño Backend - Microservicios Spring Boot

## 📋 Descripción

Backend completo desarrollado en Spring Boot para la aplicación Apaño. Proporciona todos los endpoints REST necesarios para la gestión de usuarios, eventos, likes y comentarios.

## 🛠️ Tecnologías

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (desarrollo) / MySQL/PostgreSQL (producción)
- **Java 17**
- **Lombok** (opcional)

## 📦 Estructura del Proyecto

```
Apao-Backend/
├── src/
│   ├── main/
│   │   ├── java/com/example/apao/
│   │   │   ├── config/          # Configuración (CORS, etc.)
│   │   │   ├── controller/      # Controladores REST
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # Entidades JPA
│   │   │   ├── repository/     # Repositorios JPA
│   │   │   ├── service/         # Lógica de negocio
│   │   │   └── ApaoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── build.gradle
```

## 🚀 Pasos para Ejecutar

### Prerrequisitos

- Java 17 o superior
- Gradle 7.0 o superior
- (Opcional) IDE: IntelliJ IDEA, Eclipse, VS Code

### Instalación y Ejecución

1. **Navegar al directorio del proyecto:**
   ```bash
   cd Apao-Backend
   ```

2. **Compilar el proyecto:**
   ```bash
   ./gradlew build
   ```

3. **Ejecutar la aplicación:**
   ```bash
   ./gradlew bootRun
   ```
   
   O desde un IDE, ejecutar la clase `ApaoApplication.java`

4. **Verificar que está corriendo:**
   - El servidor iniciará en: `http://localhost:8080`
   - Consola H2 disponible en: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:apao_db`
     - Usuario: `sa`
     - Contraseña: (vacía)

## 📡 Endpoints Disponibles

### Base URL
```
http://localhost:8080/api
```

### Usuarios

- `POST /api/usuarios/registro` - Registrar nuevo usuario
- `POST /api/usuarios/login` - Iniciar sesión
- `GET /api/usuarios/{id}` - Obtener usuario por ID
- `PUT /api/usuarios/{id}` - Actualizar usuario

### Eventos

- `GET /api/eventos` - Obtener todos los eventos
- `GET /api/eventos/{id}` - Obtener evento por ID
- `POST /api/eventos` - Crear nuevo evento
- `PUT /api/eventos/{id}` - Actualizar evento
- `DELETE /api/eventos/{id}` - Eliminar evento

### Likes

- `POST /api/eventos/{eventoId}/likes` - Dar like a un evento
- `DELETE /api/eventos/{eventoId}/likes/{usuarioId}` - Quitar like
- `GET /api/eventos/{eventoId}/likes` - Obtener lista de likes

### Comentarios

- `POST /api/eventos/{eventoId}/comentarios` - Agregar comentario
- `GET /api/eventos/{eventoId}/comentarios` - Obtener comentarios de un evento

## 🔧 Configuración

### Base de Datos MySQL (Configurado)

La aplicación está configurada para usar **MySQL** con **phpMyAdmin** para visualización.

**Configuración actual:**
- Base de datos: `apao_db`
- Usuario: `root`
- Contraseña: `root` (actualizar en `application.properties` si es diferente)
- Puerto: `3306`

**Ver guía completa:** `CONFIGURAR_MYSQL.md`

**Pasos rápidos:**
1. Instalar MySQL (o XAMPP que incluye MySQL + phpMyAdmin)
2. Crear base de datos: `apao_db`
3. Verificar credenciales en `application.properties`
4. Iniciar backend: `INICIAR_BACKEND.bat`
5. Las tablas se crearán automáticamente
6. Ver datos en: `http://localhost/phpmyadmin`

### Base de Datos H2 (Alternativa para desarrollo rápido)

Si prefieres usar H2 en memoria (datos se pierden al reiniciar):

1. En `build.gradle`, descomenta H2 y comenta MySQL
2. En `application.properties`, descomenta la sección H2 y comenta MySQL
3. Reinicia el backend

## 🧪 Probar Endpoints

### Usando cURL

**Registrar usuario:**
```bash
curl -X POST http://localhost:8080/api/usuarios/registro \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123",
    "name": "Test User"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/usuarios/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

**Crear evento:**
```bash
curl -X POST http://localhost:8080/api/eventos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Partido de Fútbol",
    "description": "Partido amistoso",
    "sport": "Fútbol",
    "location": "Parque Central",
    "date": 1704067200000,
    "time": "18:00",
    "maxParticipants": 22,
    "organizerId": "user-id",
    "organizerName": "Juan Pérez"
  }'
```

### Usando Postman

1. Importar colección de Postman (si está disponible)
2. O crear requests manualmente usando los endpoints listados arriba

## 🔗 Integración con App Android

El backend está completamente compatible con el cliente Android. La app Android debe configurar:

```kotlin
// En RetrofitClient.kt
private const val BASE_URL_MICROSERVICIOS = "http://10.0.2.2:8080/api/" // Emulador
// O
private const val BASE_URL_MICROSERVICIOS = "http://TU_IP:8080/api/" // Dispositivo físico
```

## 📝 Notas

- **CORS:** Configurado para permitir todas las origenes (cambiar en producción)
- **Base de datos:** H2 en memoria por defecto (cambiar a persistente en producción)
- **Validaciones:** Implementadas en los servicios
- **Manejo de errores:** Respuestas JSON con mensajes de error

## 🐛 Solución de Problemas

### Puerto 8080 ya en uso
Cambiar en `application.properties`:
```properties
server.port=8081
```

### Error de conexión desde Android
- Verificar que el servidor esté corriendo
- Verificar la IP en `RetrofitClient.kt`
- Verificar firewall/antivirus

## 📄 Licencia

[Especificar licencia]

---

**Desarrollado para el proyecto Apaño**




