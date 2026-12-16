package com.biblioteca.biblioteca.repository;

import com.biblioteca.biblioteca.model.MaterialBiblioteca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialBibliotecaRepository
        extends JpaRepository<MaterialBiblioteca, Long> {

}
