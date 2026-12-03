import modelo.Libro;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Cliente {

    static final String HOST = "localhost";
    static final int PUERTO = 8081;
    static final int TAM_BUFFER = 65507;

    public static void main(String[] args) {
        try (
                DatagramSocket socket = new DatagramSocket();
                Scanner sc = new Scanner(System.in)
        ) {
            InetAddress direccionServidor = InetAddress.getByName(HOST);
            byte[] buffer = new byte[TAM_BUFFER];

            System.out.println("(1) Listar Libros, (2) Consultar Libros, (3) salir");

            while (true) {
                String opcion = sc.nextLine().trim();

                byte[] datosOpcion = opcion.getBytes();
                socket.send(new DatagramPacket(datosOpcion, datosOpcion.length, direccionServidor, PUERTO));

                DatagramPacket paqueteRespuesta = new DatagramPacket(buffer, buffer.length);
                socket.receive(paqueteRespuesta);
                String respuesta = new String(
                        paqueteRespuesta.getData(),
                        0,
                        paqueteRespuesta.getLength()
                );
                System.out.println(respuesta);

                if ("2".equals(opcion)) {
                    String titulo = sc.nextLine().trim();
                    byte[] datosTitulo = titulo.getBytes();
                    socket.send(new DatagramPacket(datosTitulo, datosTitulo.length, direccionServidor, PUERTO));

                    DatagramPacket paqueteResultado = new DatagramPacket(buffer, buffer.length);
                    socket.receive(paqueteResultado);
                    String resultado = new String(
                            paqueteResultado.getData(),
                            0,
                            paqueteResultado.getLength()
                    );

                    if ("OBJETO".equals(resultado)) {
                        DatagramPacket paqueteObjeto = new DatagramPacket(buffer, buffer.length);
                        socket.receive(paqueteObjeto);

                        try (ObjectInputStream ois = new ObjectInputStream(
                                new ByteArrayInputStream(paqueteObjeto.getData(), 0, paqueteObjeto.getLength())
                        )) {
                            Libro libro = (Libro) ois.readObject();
                            System.out.println(
                                    libro.getTitulo() + " " + libro.getAutor() + " " + libro.getAno() + " " + libro.getCategoria()
                            );
                        }

                        DatagramPacket paqueteMenu = new DatagramPacket(buffer, buffer.length);
                        socket.receive(paqueteMenu);
                        System.out.println(new String(
                                paqueteMenu.getData(),
                                0,
                                paqueteMenu.getLength()
                        ));
                    } else {
                        System.out.println(resultado);
                    }
                } else if ("3".equals(opcion)) {
                    return;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}