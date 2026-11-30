package org.example.Ejercicio2;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class app {
    static void main(String[] args) {

        String text = "este es un ejemplo de texto para contar palabras este texto puede ser todo lo largo que quieras";
        String[] ar = text.split(" ");

        Map<String, Long> mapa = Arrays.stream(ar).collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println(mapa);

    }
}
