import modelo.Contacto;
import modelo.Peticion;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

    static List<Contacto> listaContactosServidor;
    static boolean seguir = true;
    void main(String[] args) {

        listaContactosServidor = new ArrayList<>();
        listaContactosServidor.addAll(Arrays.asList(new Contacto("Hecproll", "123546789"), new Contacto("Juanlu", "666555444")));


        try (DatagramSocket socket = new DatagramSocket(8081);
             ExecutorService executorService = Executors.newCachedThreadPool();
        ) {
            System.out.println("Servidor inicializado en el puerto: " + socket.getLocalPort() + " a la hora: " + LocalDateTime.now());
            socket.setSoTimeout(3000);
            while (seguir){

                try {
                    byte[] buffer = new byte[65507];
                    DatagramPacket packet = new DatagramPacket(buffer, 0, buffer.length);
                    socket.receive(packet);

                    executorService.execute(() -> {
                        try {
                            procesarOpcion(socket, packet);
                        } catch (IOException | ClassNotFoundException e) {
                            throw new RuntimeException(e);
                        }
                    });
                } catch (SocketTimeoutException e){

                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static void procesarOpcion(DatagramSocket socket, DatagramPacket packet) throws IOException, ClassNotFoundException {

        ByteArrayInputStream bais = new ByteArrayInputStream(packet.getData());
        ObjectInputStream ois = new ObjectInputStream(bais);
        Peticion peticion = (Peticion) ois.readObject();
        System.out.println("Peticion de tipo: " + peticion.getTipo() + (peticion.getNombre() == null? "" : " con opcion: " + peticion.getNombre()));

        switch (peticion.getTipo()){
            case BUSCAR:
                StringBuilder sb =  new StringBuilder();
                listaContactosServidor.stream().filter(s -> s.getNombre().equalsIgnoreCase(peticion.getNombre())).forEach(s -> sb.append(s.getNombre()).append(" ").append(s.getNumero()).append(" \n"));
                enviar(sb.toString(), socket, packet);
                break;
            case LISTAR:
                StringBuilder sb2 = new StringBuilder();
                listaContactosServidor.forEach(s -> sb2.append(s.getNombre()).append(": ").append(s.getNumero()).append("\n"));
                enviar(sb2.toString(), socket, packet);
                break;
            case APAGAR:
                System.out.println("Apagando servidor...");
                seguir = false;
                break;
            case OBJETO:
                listaContactosServidor.add((Contacto) peticion.obj);
                enviar("Contacto añadido correctamente", socket, packet);
                break;
        }

    }

    private static void enviar(String string, DatagramSocket socket, DatagramPacket packet) throws IOException {

        byte[] datos = string.getBytes();
        DatagramPacket packet1 = new DatagramPacket(datos, datos.length, packet.getAddress(), packet.getPort());
        socket.send(packet1);

    }

}
