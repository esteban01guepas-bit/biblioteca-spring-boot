
# Diagrama UML - Sistema de Gestión de Biblioteca

```mermaid
classDiagram

    class MaterialBiblioteca {
        <<abstract>>
        -Long id
        -String titulo
        -String autor
        -boolean disponible
        +obtenerTipo()* String
    }

    class Libro {
        -String isbn
        -Integer numeroPaginas
        +obtenerTipo() String
    }

    class Revista {
        -Integer numeroEdicion
        -String periodicidad
        +obtenerTipo() String
    }

    class MaterialBibliotecaRepository {
        <<interface>>
        +findAll()
        +findById(id)
        +save(material)
        +deleteById(id)
    }

    class MaterialBibliotecaService {
        +guardar(material)
        +listarTodos()
        +buscarPorId(id)
        +eliminar(id)
        +guardarLibro(dto)
        +guardarRevista(dto)
        +actualizarLibro(id, dto)
        +actualizarRevista(id, dto)
    }

    class MaterialBibliotecaController {
        +listarTodos()
        +buscarPorId(id)
        +guardarLibro(dto)
        +guardarRevista(dto)
        +actualizarLibro(id, dto)
        +actualizarRevista(id, dto)
        +eliminar(id)
    }

    class LibroDTO {
        -String titulo
        -String autor
        -String isbn
        -Integer numeroPaginas
    }

    class RevistaDTO {
        -String titulo
        -String autor
        -Integer numeroEdicion
        -String periodicidad
    }

    class GlobalExceptionHandler {
        +manejarErroresValidacion(ex)
        +manejarErroresGenerales(ex)
    }

    MaterialBiblioteca <|-- Libro
    MaterialBiblioteca <|-- Revista
    MaterialBibliotecaRepository --> MaterialBiblioteca
    MaterialBibliotecaService --> MaterialBibliotecaRepository
    MaterialBibliotecaService ..> LibroDTO
    MaterialBibliotecaService ..> RevistaDTO
    MaterialBibliotecaController --> MaterialBibliotecaService
    MaterialBibliotecaController ..> LibroDTO
    MaterialBibliotecaController ..> RevistaDTO
    MaterialBibliotecaController ..> GlobalExceptionHandler
```
