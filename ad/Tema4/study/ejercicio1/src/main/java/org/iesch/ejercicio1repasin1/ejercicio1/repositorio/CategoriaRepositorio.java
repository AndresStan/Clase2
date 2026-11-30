package org.iesch.ejercicio1repasin1.ejercicio1.repositorio;

import org.iesch.ejercicio1repasin1.ejercicio1.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepositorio extends JpaRepository<Categoria, Long> {
}
