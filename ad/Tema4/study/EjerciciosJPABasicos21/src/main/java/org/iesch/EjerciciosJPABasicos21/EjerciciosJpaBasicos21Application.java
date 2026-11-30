package org.iesch.EjerciciosJPABasicos21;

import org.iesch.EjerciciosJPABasicos21.repositorio.AsignaturaRepository;
import org.iesch.EjerciciosJPABasicos21.repositorio.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EjerciciosJpaBasicos21Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(EjerciciosJpaBasicos21Application.class, args);
	}

	@Autowired
	AsignaturaRepository asignaturaRepository;

	@Autowired
	EstudianteRepository estudianteRepository;

	@Override
	public void run(String... args) throws Exception {



	}
}
