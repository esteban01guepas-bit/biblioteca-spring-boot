
package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.model.MaterialBiblioteca;
import com.biblioteca.biblioteca.repository.MaterialBibliotecaRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.biblioteca.biblioteca.dto.LibroDTO;
import com.biblioteca.biblioteca.model.Libro;

import com.biblioteca.biblioteca.dto.RevistaDTO;
import com.biblioteca.biblioteca.model.Revista;

@Service
public class MaterialBibliotecaService {

    private final MaterialBibliotecaRepository repository;

    public MaterialBibliotecaService(
            MaterialBibliotecaRepository repository) {
        this.repository = repository;
    }

    // Registrar un material
    public MaterialBiblioteca guardar(MaterialBiblioteca material) {
        return repository.save(material);
    }

    // Consultar todos los materiales
    public List<MaterialBiblioteca> listarTodos() {
        return repository.findAll();
    }

    // Consultar un material por su ID
    public Optional<MaterialBiblioteca> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Eliminar un material
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public MaterialBiblioteca guardarLibro(LibroDTO dto) {
    Libro libro = new Libro(
            null,
            dto.getTitulo(),
            dto.getAutor(),
            dto.getIsbn(),
            dto.getNumeroPaginas()
    );

    return repository.save(libro);
    }

    public MaterialBiblioteca actualizarLibro(Long id, LibroDTO dto) {

    Libro libro = (Libro) repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

    libro.setTitulo(dto.getTitulo());
    libro.setAutor(dto.getAutor());
    libro.setIsbn(dto.getIsbn());
    libro.setNumeroPaginas(dto.getNumeroPaginas());

    return repository.save(libro);
    }

    public MaterialBiblioteca guardarRevista(RevistaDTO dto) {
    Revista revista = new Revista(
            null,
            dto.getTitulo(),
            dto.getAutor(),
            dto.getNumeroEdicion(),
            dto.getPeriodicidad()
    );

    return repository.save(revista);
    }

    public MaterialBiblioteca actualizarRevista(Long id, RevistaDTO dto) {

    Revista revista = (Revista) repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Revista no encontrada"));

    revista.setTitulo(dto.getTitulo());
    revista.setAutor(dto.getAutor());
    revista.setNumeroEdicion(dto.getNumeroEdicion());
    revista.setPeriodicidad(dto.getPeriodicidad());

    return repository.save(revista);
    }
}
