import java.io.Serializable;

public class Peticion implements Serializable {

    public enum Tipo {
        LISTAR,
        MOSTRAR,
        SALIR
    }

    public Tipo tipo;
    public String nombre;

    public Peticion(Tipo tipo) {
        this.tipo = tipo;
    }

    public Peticion(Tipo tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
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
                "tipo='" + tipo + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
