package org.iesch.EjercicioDeConsultas;

import org.iesch.EjercicioDeConsultas.modelo.Cliente;
import org.iesch.EjercicioDeConsultas.modelo.Coche;
import org.iesch.EjercicioDeConsultas.repositorio.ClienteRepositorio;
import org.iesch.EjercicioDeConsultas.repositorio.CocheRepositorio;
import org.iesch.EjercicioDeConsultas.repositorio.RevisionRepositorio;
import org.iesch.EjercicioDeConsultas.servicio.servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

@SpringBootApplication
public class EjercicioDeConsultasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(EjercicioDeConsultasApplication.class, args);
	}

	private static String leer(Scanner teclado, String mensaje) {
		System.out.print(mensaje);
		return teclado.hasNextLine() ? teclado.nextLine().trim() : null;
	}

	private static <T> void imprimirLista(List<T> resultados, Consumer<T> imprimir) {
		if (resultados.isEmpty()) {
			System.out.println("Sin resultados.");
		} else {
			resultados.forEach(imprimir);
		}
	}

	private static void imprimirCliente(Cliente c) {
		System.out.printf("%s | %s | %s | %s | %s | %s%n",
				c.getId(), c.getNif(), c.getNombre(), c.getDireccion(), c.getCiudad(), c.getTelefono());
	}

	private static void imprimirCoche(Coche c) {
		System.out.printf("%s | %s | %s | %s | %s%n",
				c.getMatricula(), c.getMarca(), c.getModelo(), c.getColor(), c.getPrecio());
	}

	@Autowired
	ClienteRepositorio clienteRepositorio;

	@Autowired
	CocheRepositorio cocheRepositorio;

	@Autowired
	RevisionRepositorio revisionRepositorio;

	@Autowired
	servicio servicio;



	@Override
	public void run(String... args) throws Exception {

		Scanner teclado = new Scanner(System.in);
		while (true) {
			System.out.println("""

                        1. Clientes con un coche de un color
                        2. Clientes con un coche por encima de un precio
                        3. Datos de los clientes con más coches
                        4. Coches con menos revisiones
                        5. Número de revisiones de cada coche
                        6. Cliente a partir de una matrícula
                        7. Cliente a partir de un código de revisión
                        8. Cliente y gastos a partir de un código de revisión
                        0. Salir
                        """);
			String opcion = leer(teclado, "Opción: ");
			if (opcion == null || opcion.equals("0")) {
				break;
			}
			switch (opcion) {
				case "1" -> {
					String color = leer(teclado, "Color: ");
					if (color != null) imprimirLista(servicio.clientesPorColor(color), EjercicioDeConsultasApplication::imprimirCliente);
				}
				case "2" -> {
					String texto = leer(teclado, "Precio: ");
					if (texto != null) {
						try {
							BigDecimal precio = new BigDecimal(texto.replace(',', '.'));
							imprimirLista(servicio.clientesPorPrecioMayorQue(precio), EjercicioDeConsultasApplication::imprimirCliente);
						} catch (NumberFormatException e) {
							System.out.println("Precio no válido.");
						}
					}
				}

				default -> System.out.println("Opción no válida.");
			}
		}
	}
}


