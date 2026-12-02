import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Servidor {

    private static final String RUTA = "src/main/java/media";

    public static void main(String[] args) {
        ExecutorService pool = Executors.newCachedThreadPool();

        try (DatagramSocket socket = new DatagramSocket(8081)) {
            System.out.println("Servidor UDP multicliente inicializado en el puerto: " + socket.getLocalPort());

            while (true) {
                byte[] buffer = new byte[65507];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                pool.execute(() -> procesarPeticion(socket, packet));
            }

        } catch (IOException e) {
            System.err.println("Error fatal en el servidor: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }

    private static void procesarPeticion(DatagramSocket socket, DatagramPacket packet) {
        try {
            Peticion peticion = deserializar(packet.getData(), packet.getLength());
            String respuesta;

            switch (peticion.getTipo()) {
                case LISTAR:
                    respuesta = listarFicheros(RUTA);
                    break;

                case MOSTRAR:
                    respuesta = leerFichero(RUTA, peticion.getNombreFichero());
                    break;

                case SALIR:
                    System.out.println("Cliente desconectado: " + packet.getAddress() + ":" + packet.getPort());
                    respuesta = "Hasta luego!";
                    break;

                default:
                    respuesta = "Opción no válida.";
                    break;
            }

            enviarRespuesta(respuesta, socket, packet);

        } catch (ClassNotFoundException | IOException e) {
            System.err.println("Error procesando paquete de " + packet.getAddress() + ": " + e.getMessage());
            enviarRespuesta("Error interno al procesar la petición.", socket, packet);
        }
    }

    private static String listarFicheros(String ruta) {
        Path directorio = Path.of(ruta);
        if (!Files.exists(directorio) || !Files.isDirectory(directorio)) {
            return "El directorio no existe en el servidor.";
        }

        try (Stream<Path> stream = Files.list(directorio)) {
            String lista = stream
                    .filter(Files::isRegularFile)
                    .map(p -> "- " + p.getFileName().toString())
                    .collect(Collectors.joining("\n"));

            return lista.isEmpty() ? "La carpeta está vacía." : "Lista de ficheros:\n" + lista;
        } catch (IOException e) {
            return "Error al listar los ficheros: " + e.getMessage();
        }
    }

    private static String leerFichero(String ruta, String nombreFichero) {
        if (nombreFichero == null || nombreFichero.isBlank()) {
            return "Debes indicar un nombre de fichero válido.";
        }

        Path directorioBase = Path.of(ruta).toAbsolutePath().normalize();
        Path archivo = directorioBase.resolve(nombreFichero).normalize();

        // Evita ataques de Path Traversal (que pidan "../../etc/passwd")
        if (!archivo.startsWith(directorioBase)) {
            return "Acceso denegado: ruta no permitida.";
        }

        if (!Files.exists(archivo) || !Files.isRegularFile(archivo)) {
            return "No se ha encontrado el fichero: " + nombreFichero;
        }

        try {
            return Files.readString(archivo, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "Error al leer el fichero: " + e.getMessage();
        }
    }

    private static void enviarRespuesta(String mensaje, DatagramSocket socket, DatagramPacket destino) {
        try {
            byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
            DatagramPacket paqueteRespuesta = new DatagramPacket(
                    datos,
                    datos.length,
                    destino.getAddress(),
                    destino.getPort()
            );
            socket.send(paqueteRespuesta);
        } catch (IOException e) {
            System.err.println("Error enviando respuesta: " + e.getMessage());
        }
    }

    private static Peticion deserializar(byte[] datos, int longitud) throws IOException, ClassNotFoundException {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(datos, 0, longitud);
             ObjectInputStream ois = new ObjectInputStream(bais)) {
            return (Peticion) ois.readObject();
        }
    }

}
