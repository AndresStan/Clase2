package org.iesch.ad.DemoSpringDataMongoProductos;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.iesch.ad.DemoSpringDataMongoProductos.model.Producto;
import org.iesch.ad.DemoSpringDataMongoProductos.repositorio.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoSpringDataMongoProductosApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringDataMongoProductosApplication.class, args);
	}

	@Autowired
	ProductoRepository productoRepository;

	@Override
	public void run(String... args) throws Exception {

//		Producto producto = Producto.builder().sku("BY1258XCA").nombre("Coche de juguete").categoria("Juguetes").precio(9.95).stock(12).build();
//		productoRepository.save(producto);

//		List<Producto> productosList = productoRepository.findAll();
//		System.out.println(productosList);


		// Limpieza
		productoRepository.deleteAll();

		Producto p1 = Producto.builder().sku("TEC-001").nombre("Teclado").categoria("HARDWARE").precio(19.95).stock(1).etiquetas(List.of("GAMING", "RGB", "MECANICO")).build();
		Producto p2 = Producto.builder().sku("TEC-002").nombre("Monitor").categoria("HARDWARE").precio(89.95).stock(5).etiquetas(List.of("GAMING", "RGB", "OLED")).build();
		Producto p3 = Producto.builder().sku("TEC-003").nombre("Raton").categoria("HARDWARE").precio(49.95).stock(0).etiquetas(List.of("GAMING", "RGB", "ERGONOMICO")).build();

		List<Producto> productoList = productoRepository.saveAll(Arrays.asList(p1, p2, p3));
		System.out.println("Datos guardados:");
		productoList.forEach(s-> System.out.println(s + "\n"));

		List<Producto> productosList = productoRepository.findAll();
		System.out.println("Numero de productos");
		System.out.println(productosList.stream().count());
		System.out.println("--------MOSTRAMOS-------");
		productosList.forEach(s-> System.out.println(s + "\n"));

		// Comprobacion de dirty checking , NO LO VA A CAMBIAR
		p1.setPrecio(79.99);
		// Me lo traigo de BBDD
		Optional<Producto> id_producto1 = productoRepository.findById(p1.getId());
		if (id_producto1.isPresent()){
			System.out.println("El producto existe, lo muestro");
			System.out.println(id_producto1.get());


		} else {
			System.out.println("El producto no existe");

			System.out.println(id_producto1);
		}

		// Lo saveo
		productoRepository.save(p1);

		// Verifico que ahora si que lo ha cambiado
		Producto productoTrasUpdate = productoRepository.findById(p1.getId()).orElseThrow();
		System.out.println(productoTrasUpdate);


//		Optional<Producto> productoTemp = productoRepository.findById("6b072695565f4a956228f6ff");
//		if (productoTemp.isPresent()){
//			Producto productoReal = productoTemp.get();
//			System.out.println(productoReal);
//
//		} else {
//			System.out.println("No se ha encontrado el producto");
//		}

	}
}
