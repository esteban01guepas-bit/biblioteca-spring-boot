package com.biblioteca.biblioteca;

import com.biblioteca.biblioteca.dto.LibroDTO;
import com.biblioteca.biblioteca.dto.RevistaDTO;
import com.biblioteca.biblioteca.model.Libro;
import com.biblioteca.biblioteca.repository.MaterialBibliotecaRepository;
import com.biblioteca.biblioteca.service.MaterialBibliotecaService;
import com.biblioteca.biblioteca.model.MaterialBiblioteca;
import com.biblioteca.biblioteca.model.Revista;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;



import java.util.List;

import java.util.Optional;

class MaterialBibliotecaServiceTest {

    @Mock
    private MaterialBibliotecaRepository repository;

    @InjectMocks
    private MaterialBibliotecaService service;

    @BeforeEach
    void configurar() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void debeGuardarUnLibro() {

        Libro libro = new Libro(
                null,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                464
        );

        when(repository.save(libro)).thenReturn(libro);

        Libro resultado = (Libro) service.guardar(libro);

        assertEquals("Clean Code", resultado.getTitulo());

        verify(repository, times(1)).save(libro);
    }

    @Test
void debeListarTodosLosMateriales() {

    List<Libro> libros = List.of(
            new Libro(null, "Clean Code",
                    "Robert C. Martin", "9780132350884", 464)
    );

    when(repository.findAll()).thenReturn(
            new java.util.ArrayList<>(libros)
    );

    List<MaterialBiblioteca> resultado = service.listarTodos();

    assertEquals(1, resultado.size());
    assertEquals("Clean Code", resultado.get(0).getTitulo());

    verify(repository, times(1)).findAll();
    }

    @Test
    void debeBuscarMaterialPorId() {

    Libro libro = new Libro(
            4L,
            "Clean Code",
            "Robert C. Martin",
            "9780132350884",
            464
    );

    when(repository.findById(4L))
            .thenReturn(Optional.of(libro));

    Optional<MaterialBiblioteca> resultado =
            service.buscarPorId(4L);

    assertTrue(resultado.isPresent());
    assertEquals("Clean Code", resultado.get().getTitulo());

    verify(repository, times(1)).findById(4L);
    }

    @Test
    void debeEliminarMaterial() {

    Long id = 4L;

    service.eliminar(id);

    verify(repository, times(1)).deleteById(id);
    }

    @Test
    void debeActualizarLibro() {

    Libro libro = new Libro(
            4L,
            "Clean Code",
            "Robert C. Martin",
            "9780132350884",
            464
    );

    LibroDTO dto = new LibroDTO();
    dto.setTitulo("Clean Code Segunda Edicion");
    dto.setAutor("Robert C. Martin");
    dto.setIsbn("9780132350884");
    dto.setNumeroPaginas(500);

    when(repository.findById(4L))
            .thenReturn(Optional.of(libro));

    when(repository.save(any(Libro.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    MaterialBiblioteca resultado = service.actualizarLibro(4L, dto);

    assertEquals("Clean Code Segunda Edicion", resultado.getTitulo());
    assertEquals(500, ((Libro) resultado).getNumeroPaginas());

    verify(repository, times(1)).save(any(Libro.class));
    }

    @Test
    void debeActualizarRevista() {

    Revista revista = new Revista(
            2L,
            "National Geographic",
            "National Geographic Society",
            250,
            "Mensual"
    );

    RevistaDTO dto = new RevistaDTO();
    dto.setTitulo("National Geographic Especial");
    dto.setAutor("National Geographic Society");
    dto.setNumeroEdicion(251);
    dto.setPeriodicidad("Mensual");

    when(repository.findById(2L))
            .thenReturn(Optional.of(revista));

    when(repository.save(any(Revista.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    MaterialBiblioteca resultado = service.actualizarRevista(2L, dto);

    assertEquals("National Geographic Especial", resultado.getTitulo());
    assertEquals(251, ((Revista) resultado).getNumeroEdicion());

    verify(repository, times(1)).save(any(Revista.class));
    }
}