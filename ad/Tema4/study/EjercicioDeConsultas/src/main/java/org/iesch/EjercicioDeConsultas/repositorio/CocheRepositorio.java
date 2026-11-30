package org.iesch.EjercicioDeConsultas.repositorio;

import org.iesch.EjercicioDeConsultas.DTOs.ClienteDto;
import org.iesch.EjercicioDeConsultas.modelo.Cliente;
import org.iesch.EjercicioDeConsultas.modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;


@Repository
public interface CocheRepositorio extends JpaRepository<Coche, String> {


    List<Coche> findDistinctByColor(String color);

    List<Coche> findDistinctByPrecioGreaterThan(BigDecimal precio);

    @Query("SELECT c.nombre, c.nif, c.ciudad FROM Coche c GROUP BY c.nombre, c.nif, c.ciudad ORDER BY COUNT(c) DESC LIMIT 1")
    List<ClienteDto> obtenerClienteConMasCoches();
}
