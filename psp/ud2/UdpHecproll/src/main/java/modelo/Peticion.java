package modelo;

import java.io.Serializable;

public class Peticion implements Serializable {

    public enum Tipo {
        LISTAR,
        BUSCAR,
        APAGAR,
        OBJETO
    }

    public Tipo tipo;
    public String nombre;
    public Serializable obj;

    public Peticion(Tipo tipo, Serializable obj) {
        this.tipo = tipo;
        this.obj = obj;
    }

    public Peticion(Tipo tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public Peticion() {
    }

    public Peticion(Tipo tipo) {
        this.tipo = tipo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Peticion{" +
                "tipo=" + tipo +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
