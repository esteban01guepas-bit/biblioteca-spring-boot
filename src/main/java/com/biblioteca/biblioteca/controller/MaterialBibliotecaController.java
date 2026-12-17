
package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.model.MaterialBiblioteca;
import com.biblioteca.biblioteca.service.MaterialBibliotecaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.biblioteca.biblioteca.dto.LibroDTO;
import jakarta.validation.Valid;

import com.biblioteca.biblioteca.dto.RevistaDTO;

@RestController
@RequestMapping("/api/materiales")
public class MaterialBibliotecaController {

    private final MaterialBibliotecaService service;

    public MaterialBibliotecaController(
            MaterialBibliotecaService service) {
        this.service = service;
    }

    // Consultar todos los materiales
    @GetMapping
    public ResponseEntity<List<MaterialBiblioteca>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // Consultar material por ID
    @GetMapping("/{id}")
    public ResponseEntity<MaterialBiblioteca> buscarPorId(
            @PathVariable Long id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar material
    @PostMapping
    public ResponseEntity<MaterialBiblioteca> guardar(
            @RequestBody MaterialBiblioteca material) {

        return ResponseEntity.ok(service.guardar(material));
    }

    // Eliminar material
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (service.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/libros")
    public ResponseEntity<MaterialBiblioteca> guardarLibro(
        @Valid @RequestBody LibroDTO dto) {

    return ResponseEntity
            .status(201)
            .body(service.guardarLibro(dto));
    }

    @PutMapping("/libros/{id}")
    public ResponseEntity<MaterialBiblioteca> actualizarLibro(
        @PathVariable Long id,
        @Valid @RequestBody LibroDTO dto) {

    return ResponseEntity.ok(service.actualizarLibro(id, dto));
    }

    @PutMapping("/revistas/{id}")
    public ResponseEntity<MaterialBiblioteca> actualizarRevista(
        @PathVariable Long id,
        @Valid @RequestBody RevistaDTO dto) {

    return ResponseEntity.ok(service.actualizarRevista(id, dto));
    }

    @PostMapping("/revistas")
    public ResponseEntity<MaterialBiblioteca> guardarRevista(
            @Valid @RequestBody RevistaDTO dto) {

        return ResponseEntity
                .status(201)
                .body(service.guardarRevista(dto));
    }
}
