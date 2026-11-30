package org.iesch.EjercicioDeConsultas.DTOs;

import jakarta.persistence.Entity;


public record ClienteDto (String nif, String nombre, String ciudad) {
}
