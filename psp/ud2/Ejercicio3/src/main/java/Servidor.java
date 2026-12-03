import modelo.Libro;

import java.io.IOException;
import java.net.ServerSocket;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

    static boolean[] estado = {true};
    static String variableDeStop = "CORTO";
    static String variableDeObjeto = "OBJETO";
    static String variableDeCambio = "CAMBIO";

    List<Libro> listaLibros = new ArrayList<>(List.of(
            new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605.0, "Novela"),
            new Libro("Cien años de soledad", "Gabriel García Márquez", 1967.0, "Realismo mágico"),
            new Libro("1984", "George Orwell", 1949.0, "Ciencia ficción"),
            new Libro("El señor de los anillos", "J. R. R. Tolkien", 1954.0, "Fantasía"),
            new Libro("Clean Code", "Robert C. Martin", 2008.0, "Programación"),
            new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001.0, "Misterio"),
            new Libro("Rayuela", "Julio Cortázar", 1963.0, "Novela"),
            new Libro("Dune", "Frank Herbert", 1965.0, "Ciencia ficción"),
            new Libro("El nombre de la rosa", "Umberto Eco", 1980.0, "Histórica"),
            new Libro("Crimen y castigo", "Fiódor Dostoyevski", 1866.0, "Clásico"),
            new Libro("Fahrenheit 451", "Ray Bradbury", 1953.0, "Ciencia ficción"),
            new Libro("El principito", "Antoine de Saint-Exupéry", 1943.0, "Fábula"),
            new Libro("Sapiens", "Yuval Noah Harari", 2011.0, "Ensayo"),
            new Libro("Pedro Páramo", "Juan Rulfo", 1955.0, "Realismo mágico"),
            new Libro("Effective Java", "Joshua Bloch", 2001.0, "Programación")
    ));

    static void main(String[] args) {
        Servidor servidor = new Servidor();



        try (ServerSocket serverSocket = new ServerSocket(8081)) {
            System.out.println("Servidor inicializado en el puerto: " + serverSocket.getLocalPort() + " el " + LocalDateTime.now());
            while (estado[0]){

                new Thread(new ServidorThread(serverSocket.accept(), servidor)).start();

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Libro> listarLibros() {
        return listaLibros;
    }

    public Libro buscarLibro(String nombre) {
        Libro devolver;
        for (Libro l : listaLibros){
            if (l.getTitulo().equalsIgnoreCase(nombre)){
                return l;
            }
        }
        return null;

    }
}
