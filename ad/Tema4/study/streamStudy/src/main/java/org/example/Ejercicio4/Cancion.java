package org.example.Ejercicio4;

import java.util.Objects;

public class Cancion {
    String titulo;
    String cantante;

    public Cancion(String titulo, String cantante) {
        this.titulo = titulo;
        this.cantante = cantante;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, cantante);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        Cancion cancion = (Cancion) obj;
        return Objects.equals(titulo, cancion.getTitulo()) && Objects.equals(cantante, cancion.getCantante());
    }

    @Override
    public String toString() {
        return "Cancion{" +
                "titulo='" + titulo + '\'' +
                ", cantante='" + cantante + '\'' +
                '}';
    }
}

