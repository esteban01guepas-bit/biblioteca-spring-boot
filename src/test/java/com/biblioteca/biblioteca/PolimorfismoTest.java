
package com.biblioteca.biblioteca;

import com.biblioteca.biblioteca.model.Libro;
import com.biblioteca.biblioteca.model.Revista;
import com.biblioteca.biblioteca.model.MaterialBiblioteca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PolimorfismoTest {

    @Test
    void verificarPolimorfismo() {

        MaterialBiblioteca material1 = new Libro();
        MaterialBiblioteca material2 = new Revista();

        assertEquals("Libro", material1.obtenerTipo());
        assertEquals("Revista", material2.obtenerTipo());
    }
}
