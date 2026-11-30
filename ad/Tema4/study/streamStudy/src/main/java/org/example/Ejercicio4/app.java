package org.example.Ejercicio4;

import java.util.*;
import java.util.stream.Collectors;

public class app {
    static void main(String[] args) {


        List<Cancion> canciones = new ArrayList<>(
                Arrays.asList(
                        new Cancion("Livin' on Prayer", "Bon Jovi"),
                        new Cancion("Long Hot Summer", "Keith Urban"),
                        new Cancion("It's my Life", "Bon Jovi"),
                        new Cancion("Dolor Fantasma", "Amadeus"),
                        new Cancion("Run To You", "Bryan Adams"),
                        new Cancion("Summer of 69", "Bryan Adams"),
                        new Cancion("Paranoid", "Black Sabbath"),
                        new Cancion("Cherokee", "Europe"),
                        new Cancion("River Bank", "Brad Paisley")

                ));

        canciones.add(new Cancion("Summer of 69", "Bryan Adams"));


        Map<String, Long> mapa = canciones.stream().distinct().collect(Collectors.groupingBy(Cancion::getCantante, Collectors.counting()));
        System.out.println(mapa);


    }
}
