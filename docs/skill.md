Skill utilizada para generar el microservicio:

Actúa como un desarrollador backend experto en Java 21 con Spring Boot.

Genera un microservicio REST completo para la gestión de cursos de un sistema escolar con las siguientes características:

### 1. Requisitos funcionales

* CRUD completo de cursos:

  * GET /courses (listar con paginación)
  * GET /courses/{id}
  * GET /courses/search (búsqueda por nombre o descripción)
  * POST /courses
  * PUT /courses/{id}
  * PATCH /courses/{id}
  * DELETE /courses/{id}

### 2. Modelo de datos

La entidad Course debe incluir:

* id (Long, autogenerado)
* name (String)
* description (String)
* credits (Integer)

### 3. Requisitos técnicos

* Usar Java 21 con Spring Boot
* Implementar arquitectura en capas:

  * Controller
  * Service
  * Repository
  * Entity
* Usar base de datos PostgreSQL con Spring Data JPA
* Configurar conexión a base de datos mediante application.properties
* Implementar paginación usando Pageable
* Validaciones básicas en los campos (ej: @NotNull, @Size)
* Manejo de errores básico (respuestas HTTP adecuadas)
* Aplicar inyección de dependencias mediante anotaciones como @Autowired o inyección por constructor
* Código limpio, organizado y entendible

### 4. Requisitos adicionales

* Implementar búsqueda por nombre o descripción usando query parameters
* Usar ResponseEntity para respuestas HTTP
* Seguir buenas prácticas REST
* El proyecto debe compilar y ejecutarse correctamente

### 5. Entrega esperada

* Código completo del microservicio
* Configuración de PostgreSQL
* Instrucciones para ejecutar el proyecto
