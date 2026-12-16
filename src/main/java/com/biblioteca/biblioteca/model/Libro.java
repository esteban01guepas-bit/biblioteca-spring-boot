
package com.biblioteca.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("LIBRO")
public class Libro extends MaterialBiblioteca {

    private String isbn;
    private int numeroPaginas;

    public Libro() {
        super();
    }

    public Libro(Long id, String titulo, String autor,
                 String isbn, int numeroPaginas) {
        super(id, titulo, autor);
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String obtenerTipo() {
        return "Libro";
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
}
