# Sistema de Gestión de Incidencias API

API REST desarrollada con Java y Spring Boot para gestionar incidencias dentro de un flujo básico de soporte técnico.

El proyecto aplica una estructura basada en arquitectura hexagonal, separando la lógica de negocio de los detalles técnicos como controladores REST, persistencia con JPA, configuración de base de datos y documentación con Swagger/OpenAPI.

## Objetivo del proyecto

El objetivo de este proyecto es reforzar conocimientos de desarrollo backend aplicando buenas prácticas en la construcción de APIs REST, incluyendo:

- Separación de responsabilidades
- Arquitectura hexagonal
- Validaciones de entrada
- Manejo centralizado de errores
- Persistencia con PostgreSQL
- Documentación de endpoints con Swagger/OpenAPI
- Automatización básica con GitHub Actions

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Jakarta Validation
- Maven
- Swagger / OpenAPI
- GitHub Actions
- Postman

## Arquitectura del proyecto

El proyecto sigue una organización basada en arquitectura hexagonal.

```txt
src/main/java/com/angelbarrios/incidencias/
├── application/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   ├── mapper/
│   └── usecase/
│
├── domain/
│   ├── exception/
│   ├── model/
│   └── port/
│       ├── in/
│       └── out/
│
├── infrastructure/
│   ├── adapter/
│   │   ├── in/
│   │   │   └── rest/
│   │   └── out/
│   │       └── persistence/
│   └── config/
│
└── SistemaIncidenciasApiApplication.java
```

## Capas principales

### Domain

Contiene el modelo principal de negocio, reglas básicas y puertos de entrada y salida.

Incluye:

- `Incidencia`
- `Prioridad`
- `EstadoIncidencia`
- Excepciones de dominio
- Puertos de entrada y salida

### Application

Contiene los casos de uso y los DTOs de entrada/salida.

Incluye:

- Servicio de gestión de incidencias
- DTOs de request
- DTOs de response
- Mapper de respuesta

### Infrastructure

Contiene los detalles técnicos de la aplicación.

Incluye:

- Controladores REST
- Entidades JPA
- Repositorios Spring Data
- Adaptadores de persistencia
- Configuración de Beans
- Configuración de OpenAPI

## Funcionalidades implementadas

- Crear incidencia
- Consultar todas las incidencias
- Consultar incidencia por ID
- Actualizar incidencia
- Cambiar estado de incidencia
- Eliminar incidencia
- Validar datos de entrada
- Manejar errores de forma centralizada
- Documentar endpoints con Swagger/OpenAPI

## Modelo de incidencia

Una incidencia contiene los siguientes datos principales:

- `id`
- `titulo`
- `descripcion`
- `prioridad`
- `estado`
- `fechaCreacion`
- `fechaActualizacion`

## Prioridades disponibles

```txt
BAJA
MEDIA
ALTA
CRITICA
```

## Estados disponibles

```txt
ABIERTA
EN_PROCESO
RESUELTA
CERRADA
```

## Reglas de negocio aplicadas

- Una incidencia se crea inicialmente con estado `ABIERTA`.
- No se permite crear una incidencia sin título.
- No se permite crear una incidencia sin descripción.
- La prioridad es obligatoria.
- No se permite cambiar el estado de una incidencia cerrada.
- Una incidencia solo puede cerrarse si previamente está en estado `RESUELTA`.

## Flujo básico de estados

```txt
ABIERTA → EN_PROCESO → RESUELTA → CERRADA
```

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/incidencias` | Crea una nueva incidencia |
| GET | `/api/incidencias` | Obtiene todas las incidencias |
| GET | `/api/incidencias/{id}` | Obtiene una incidencia por ID |
| PUT | `/api/incidencias/{id}` | Actualiza una incidencia existente |
| PATCH | `/api/incidencias/{id}/estado` | Cambia el estado de una incidencia |
| DELETE | `/api/incidencias/{id}` | Elimina una incidencia |

## Ejemplo de creación de incidencia

### Request

```json
{
  "titulo": "Error al iniciar sesión",
  "descripcion": "El usuario no puede acceder al sistema con credenciales válidas.",
  "prioridad": "ALTA"
}
```

### Response

```json
{
  "id": 1,
  "titulo": "Error al iniciar sesión",
  "descripcion": "El usuario no puede acceder al sistema con credenciales válidas.",
  "prioridad": "ALTA",
  "estado": "ABIERTA",
  "fechaCreacion": "2026-07-08T01:00:00",
  "fechaActualizacion": "2026-07-08T01:00:00"
}
```

## Manejo de errores

La API devuelve respuestas estandarizadas para errores comunes.

### Incidencia no encontrada

```json
{
  "timestamp": "2026-07-08T01:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "No se encontró la incidencia con ID: 99",
  "path": "/api/incidencias/99",
  "validationErrors": null
}
```

### Error de validación

```json
{
  "timestamp": "2026-07-08T01:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "La solicitud contiene datos inválidos.",
  "path": "/api/incidencias",
  "validationErrors": {
    "titulo": "El título de la incidencia es obligatorio."
  }
}
```

## Variables de entorno

La aplicación utiliza variables de entorno para evitar exponer credenciales en el repositorio.

Ejemplo:

```env
DB_URL=jdbc:postgresql://localhost:5432/incidencias_db
DB_USERNAME=postgres
DB_PASSWORD=TU_PASSWORD_LOCAL
```

El archivo `application.properties` está preparado para leer estas variables:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/incidencias_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}
```

## Ejecución local

### 1. Clonar el repositorio

### 2. Entrar al proyecto

```bash
cd sistema-incidencias-api
```

### 3. Crear la base de datos en PostgreSQL

```sql
CREATE DATABASE incidencias_db;
```

### 4. Configurar variable de entorno para la contraseña

En PowerShell:

```powershell
$env:DB_PASSWORD="TU_PASSWORD_LOCAL"
```

### 5. Ejecutar el proyecto

```powershell
.\mvnw.cmd spring-boot:run
```

La API quedará disponible en:

```txt
http://localhost:8080
```

## Documentación Swagger

Con el proyecto en ejecución, Swagger UI estará disponible en:

```txt
http://localhost:8080/swagger-ui/index.html
```

También se puede consultar la especificación OpenAPI en:

```txt
http://localhost:8080/v3/api-docs
```

## Pruebas y verificación

Para compilar el proyecto y ejecutar las pruebas:

```powershell
$env:DB_PASSWORD="TU_PASSWORD_LOCAL"
.\mvnw.cmd clean verify
```

## Integración continua

El proyecto incluye un workflow de GitHub Actions para validar automáticamente el build.

El flujo ejecuta:

- Checkout del repositorio
- Configuración de Java
- Configuración de PostgreSQL temporal
- Compilación del proyecto
- Ejecución de pruebas

Archivo:

```txt
.github/workflows/ci.yml
```

## Estado del proyecto

Proyecto en desarrollo.

Funcionalidades completadas:

- CRUD base de incidencias
- Persistencia con PostgreSQL
- Validaciones de entrada
- Manejo global de errores
- Documentación con Swagger/OpenAPI
- Configuración por variables de entorno
- Pipeline básico con GitHub Actions

## Próximas mejoras

- Agregar paginación y filtros por estado o prioridad
- Implementar soft delete
- Agregar pruebas unitarias para casos de uso
- Agregar pruebas de integración para controladores
- Agregar Docker Compose para entorno local
- Implementar autenticación con JWT en una segunda fase

## Autor

Desarrollado por Angel Barrios.