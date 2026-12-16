
package com.biblioteca.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("REVISTA")
public class Revista extends MaterialBiblioteca {

    private int numeroEdicion;
    private String periodicidad;

    public Revista() {
        super();
    }

    public Revista(Long id, String titulo, String autor,
                   int numeroEdicion, String periodicidad) {
        super(id, titulo, autor);
        this.numeroEdicion = numeroEdicion;
        this.periodicidad = periodicidad;
    }

    @Override
    public String obtenerTipo() {
        return "Revista";
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }
}
