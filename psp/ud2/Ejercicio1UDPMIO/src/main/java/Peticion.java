import java.io.Serializable;

public class Peticion implements Serializable {

    public enum Tipo {
        LISTAR,
        MOSTRAR,
        SALIR
    }

    private final Tipo tipo;
    private final String nombreFichero;

    // Constructor para LISTAR y SALIR
    public Peticion(Tipo tipo) {
        this.tipo = tipo;
        this.nombreFichero = null;
    }

    // Constructor para MOSTRAR
    public Peticion(Tipo tipo, String nombreFichero) {
        this.tipo = tipo;
        this.nombreFichero = nombreFichero;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getNombreFichero() {
        return nombreFichero;
    }
}
