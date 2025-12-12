# CRUD Estudiantes - Guía de Configuración

## 📋 Configuración del Proyecto

Este proyecto usa Spring Boot con PostgreSQL para gestionar estudiantes.

### 1. Configuración de la Base de Datos

Las credenciales de la base de datos se configuran en el archivo:
`src/main/resources/application.properties`

Edita el archivo con tus credenciales de PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://tu-host:5432/tu-base-de-datos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

**Ejemplo para base de datos local:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/estudiantes_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 2. Instalar dependencias

```bash
mvnw.cmd clean install
```

### 3. Ejecutar la aplicación

```bash
mvnw.cmd spring-boot:run
```

La aplicación se ejecutará en `http://localhost:8080`

## 🔌 Endpoints disponibles

### Obtener todos los estudiantes
```
GET http://localhost:8080/api/estudiantes
```

### Crear un estudiante
```
POST http://localhost:8080/api/estudiantes
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Pérez"
}
```

### Actualizar un estudiante
```
PUT http://localhost:8080/api/estudiantes/{id}
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "García"
}
```

### Eliminar un estudiante
```
DELETE http://localhost:8080/api/estudiantes/{id}
```

## 🛠️ Tecnologías

- Java 21
- Spring Boot 4.0.0
- PostgreSQL
- Lombok
- Spring Data JPA
- Hibernate

