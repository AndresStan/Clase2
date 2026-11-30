package org.example.Ejercicio1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class app {
    private static final long TAMANO_REGISTRO = 10;

    static void main(String[] args) {

        List<Producto> productos = new ArrayList<>();

        productos.add(new Producto(1, "Portátil Gaming", 1250.99, true, 'E'));
        productos.add(new Producto(2, "Ratón Inalámbrico", 25.50, false, 'E'));
        productos.add(new Producto(3, "Camiseta Algodón", 19.95, true, 'R'));
        productos.add(new Producto(4, "Pantalón Vaquero", 45.00, false, 'R'));
        productos.add(new Producto(5, "Cafetera Exprés", 89.90, true, 'H'));
        productos.add(new Producto(6, "Silla Ergonómica", 199.00, false, 'H'));
        productos.add(new Producto(7, "Auriculares Bluetooth", 59.99, true, 'E'));
        productos.add(new Producto(8, "Zapatillas Running", 74.50, false, 'D'));
        productos.add(new Producto(9, "Mochila Deportiva", 32.00, true, 'D'));
        productos.add(new Producto(10, "Teclado Mecánico", 85.75, false, 'E'));

        Map<Boolean, Long> ej = productos.stream().collect(Collectors.groupingBy(Producto::isDescuento, Collectors.counting()));
        System.out.println(ej);
    }
}
