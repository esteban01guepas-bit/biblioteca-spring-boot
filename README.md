
# Sistema de Gestión de Biblioteca

## 1. Descripción

Aplicación web desarrollada con Java y Spring Boot para gestionar materiales de una biblioteca mediante una API REST.

El sistema permite registrar, consultar, actualizar y eliminar libros y revistas, utilizando una base de datos MySQL.

## 2. Objetivo

Aplicar los conceptos de programación orientada a objetos, arquitectura por capas, persistencia de datos, validaciones y pruebas unitarias en el desarrollo de una aplicación.

## 3. Tecnologías utilizadas

- Java 21
- Spring Boot
- Maven
- Spring Data JPA
- Hibernate
- MySQL 8
- Jakarta Validation
- JUnit 5
- Mockito
- Postman
- Git

## 4. Arquitectura del proyecto

El proyecto está organizado por capas:

- **Model:** contiene las entidades del sistema.
- **Repository:** gestiona el acceso a la base de datos.
- **Service:** contiene la lógica de negocio.
- **Controller:** expone los endpoints de la API REST.
- **DTO:** transporta y valida los datos recibidos.
- **Exception:** centraliza el manejo de excepciones.

## 5. Funcionalidades

- Registrar libros.
- Registrar revistas.
- Consultar todos los materiales.
- Consultar materiales por identificador.
- Actualizar libros.
- Actualizar revistas.
- Eliminar materiales.
- Validar los datos de entrada.
- Gestionar errores mediante respuestas HTTP.

## 6. Programación orientada a objetos

El proyecto aplica los cuatro pilares de la programación orientada a objetos:

- **Abstracción:** MaterialBiblioteca define una estructura común para los materiales.
- **Encapsulamiento:** los atributos de las entidades son privados y se accede a ellos mediante getters y setters.
- **Herencia:** Libro y Revista heredan de MaterialBiblioteca.
- **Polimorfismo:** cada tipo de material implementa su propio método obtenerTipo().

## 7. Pruebas

Se implementaron pruebas unitarias con JUnit 5 y Mockito para verificar las operaciones principales del servicio.

También se realizaron pruebas de integración manual mediante Postman para comprobar los endpoints y las respuestas HTTP.

## 8. Ejecución

Requisitos:
- Java 21.
- MySQL 8.
- Maven Wrapper incluido en el proyecto.

Configurar la conexión a MySQL en:

src/main/resources/application.properties

Crear previamente la base de datos biblioteca_db.

Ejecutar las pruebas:

    .\mvnw.cmd test

Ejecutar la aplicación:

    .\mvnw.cmd spring-boot:run

La API estará disponible en:

    http://localhost:8080

## 9. Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/materiales | Listar materiales |
| GET | /api/materiales/{id} | Consultar material |
| POST | /api/materiales/libros | Registrar libro |
| POST | /api/materiales/revistas | Registrar revista |
| PUT | /api/materiales/libros/{id} | Actualizar libro |
| PUT | /api/materiales/revistas/{id} | Actualizar revista |
| DELETE | /api/materiales/{id} | Eliminar material |

## 10. Autor

Proyecto académico desarrollado como ejercicio de mejoramiento profesional en Java y desarrollo de software.

## 11. Diagrama UML

El siguiente diagrama representa la arquitectura y las relaciones entre las clases principales del sistema.

Consultar el archivo [Diagrama de clases](docs/diagrama-clases.md).