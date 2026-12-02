import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO_SERVIDOR = 8081;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket();
             Scanner sc = new Scanner(System.in)) {

             InetAddress ipServidor = InetAddress.getByName(HOST);

            while (true) {
                System.out.println("\n(1) Listar ficheros | (2) Mostrar fichero | (3) Salir");
                System.out.print("Elige una opción: ");
                String opcion = sc.nextLine().trim();
                Peticion peticion = null;
                switch (opcion) {
                    case "1":
                        peticion = new Peticion(Peticion.Tipo.LISTAR);
                        break;
                    case "2":
                        System.out.print("Introduce el nombre del fichero: ");
                        String nombreFichero = sc.nextLine().trim();
                        peticion = new Peticion(Peticion.Tipo.MOSTRAR, nombreFichero);
                        break;
                    case "3":
                        peticion = new Peticion(Peticion.Tipo.SALIR);
                        return;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                        continue; // Vuelve al principio del bucle sin enviar nada al servidor
                }
                try {
                    enviarPeticion(peticion, socket, ipServidor, PUERTO_SERVIDOR);
                    System.out.println(recibirRespuesta(socket));
                } catch (SocketTimeoutException e) {
                    System.err.println("Error: El servidor no respondió a tiempo (Timeout).");
                }
            }
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }

    private static void enviarPeticion(Peticion peticion, DatagramSocket socket, InetAddress ip, int puerto) throws IOException {
        byte[] datos = serializar(peticion);
        DatagramPacket paqueteSalida = new DatagramPacket(datos, datos.length, ip, puerto);
        socket.send(paqueteSalida);
    }

    private static String recibirRespuesta(DatagramSocket socket) throws IOException {
        byte[] buffer = new byte[65507];
        DatagramPacket paqueteEntrada = new DatagramPacket(buffer, buffer.length);
        socket.receive(paqueteEntrada);
        return new String(paqueteEntrada.getData(), 0, paqueteEntrada.getLength(), StandardCharsets.UTF_8);
    }

    private static byte[] serializar(Peticion peticion) throws IOException {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(peticion);
            return baos.toByteArray();
        }
    }
}
