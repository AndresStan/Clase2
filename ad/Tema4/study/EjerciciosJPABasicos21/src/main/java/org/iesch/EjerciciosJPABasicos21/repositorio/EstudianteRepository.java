package org.iesch.EjerciciosJPABasicos21.repositorio;


import org.iesch.EjerciciosJPABasicos21.models.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}
