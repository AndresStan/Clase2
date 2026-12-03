import modelo.Libro;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

    static final int PUERTO = 8081;
    static final int TAM_BUFFER = 65507;
    static final String MENU = "(1) Listar Libros, (2) Consultar Libros, (3) salir";

    static final List<modelo.Libro> listaLibros = new ArrayList<>(List.of(
            new modelo.Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605.0, "Novela"),
            new modelo.Libro("Cien años de soledad", "Gabriel García Márquez", 1967.0, "Realismo mágico"),
            new modelo.Libro("1984", "George Orwell", 1949.0, "Ciencia ficción"),
            new modelo.Libro("El señor de los anillos", "J. R. R. Tolkien", 1954.0, "Fantasía"),
            new modelo.Libro("Clean Code", "Robert C. Martin", 2008.0, "Programación"),
            new modelo.Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001.0, "Misterio"),
            new modelo.Libro("Rayuela", "Julio Cortázar", 1963.0, "Novela"),
            new modelo.Libro("Dune", "Frank Herbert", 1965.0, "Ciencia ficción"),
            new modelo.Libro("El nombre de la rosa", "Umberto Eco", 1980.0, "Histórica"),
            new Libro("Crimen y castigo", "Fiódor Dostoyevski", 1866.0, "Clásico"),
            new modelo.Libro("Fahrenheit 451", "Ray Bradbury", 1953.0, "Ciencia ficción"),
            new Libro("El principito", "Antoine de Saint-Exupéry", 1943.0, "Fábula"),
            new modelo.Libro("Sapiens", "Yuval Noah Harari", 2011.0, "Ensayo"),
            new modelo.Libro("Pedro Páramo", "Juan Rulfo", 1955.0, "Realismo mágico"),
            new modelo.Libro("Effective Java", "Joshua Bloch", 2001.0, "Programación")
    ));

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
            System.out.println("Servidor UDP iniciado en el puerto: " + PUERTO + " el " + LocalDateTime.now());
            byte[] buffer = new byte[TAM_BUFFER];

            while (true) {
                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);

                InetAddress ipCliente = peticion.getAddress();
                int puertoCliente = peticion.getPort();
                String recibido = new String(peticion.getData(), 0, peticion.getLength());

                gestionarPeticion(socket, ipCliente, puertoCliente, recibido);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void gestionarPeticion(DatagramSocket socket, InetAddress ipCliente, int puertoCliente, String mensaje)
            throws IOException {
        int caso;
        try {
            caso = Integer.parseInt(mensaje);
        } catch (NumberFormatException e) {
            caso = 99;
        }

        switch (caso) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (Libro l : listaLibros) {
                    sb.append(l.getTitulo()).append("\n");
                }
                sb.append(MENU);
                enviarTexto(socket, ipCliente, puertoCliente, sb.toString());
                break;

            case 2:
                enviarTexto(socket, ipCliente, puertoCliente, "Indica el nombre del libro a buscar");

                byte[] bufferTitulo = new byte[TAM_BUFFER];
                DatagramPacket paqueteTitulo = new DatagramPacket(bufferTitulo, bufferTitulo.length);
                socket.receive(paqueteTitulo);

                String tituloBuscado = new String(
                        paqueteTitulo.getData(),
                        0,
                        paqueteTitulo.getLength(),
                        StandardCharsets.UTF_8
                ).trim();

                modelo.Libro libro = buscarLibro(tituloBuscado);
                if (libro == null) {
                    enviarTexto(socket, ipCliente, puertoCliente, "Libro no encontrado\n" + MENU);
                } else {
                    enviarTexto(socket, ipCliente, puertoCliente, "OBJETO");
                    enviarObjeto(socket, ipCliente, puertoCliente, libro);
                    enviarTexto(socket, ipCliente, puertoCliente, MENU);
                }
                break;

            case 3:
                enviarTexto(socket, ipCliente, puertoCliente, "Adios!");
                break;

            default:
                enviarTexto(socket, ipCliente, puertoCliente, "Opcion invalida\n" + MENU);
                break;
        }
    }

    private static void enviarTexto(DatagramSocket socket, InetAddress ip, int puerto, String texto) throws IOException {
        byte[] datos = texto.getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(datos, datos.length, ip, puerto));
    }

    private static void enviarObjeto(DatagramSocket socket, InetAddress ip, int puerto, Object obj) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(obj);
        }
        byte[] datos = baos.toByteArray();
        socket.send(new DatagramPacket(datos, datos.length, ip, puerto));
    }

    public static modelo.Libro buscarLibro(String nombre) {
        for (modelo.Libro l : listaLibros) {
            if (l.getTitulo().equalsIgnoreCase(nombre)) {
                return l;
            }
        }
        return null;
    }
}