package org.iesch.EjercicioDeConsultas.repositorio;

import org.iesch.EjercicioDeConsultas.modelo.Cliente;
import org.iesch.EjercicioDeConsultas.modelo.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RevisionRepositorio extends JpaRepository<Revision, String> {
}
