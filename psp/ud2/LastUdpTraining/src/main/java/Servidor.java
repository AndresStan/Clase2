import modelo.Contacto;
import modelo.Peticion;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

    static List<Contacto> listaServidorContactos;



    void main(String[] args) throws SocketException {

        listaServidorContactos = new ArrayList<>();
        listaServidorContactos.addAll(Arrays.asList(new Contacto("Andres", "643633410"), new Contacto("Luis", "616616616")));


        try (DatagramSocket socket = new DatagramSocket(8081);
             ExecutorService executorService = Executors.newCachedThreadPool();
        ){
            System.out.println("Servidor iniciado en puerto: " + socket.getLocalPort() + " el:" + LocalDateTime.now());

            while (true){

                byte[] buffer = new byte[65507];
                DatagramPacket packet = new DatagramPacket(buffer, 0, buffer.length);
                socket.receive(packet);
                executorService.execute(() -> {
                    try {
                        procesarPeticion(socket, packet);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                });


            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    private static void procesarPeticion(DatagramSocket socket, DatagramPacket packet) throws IOException, ClassNotFoundException {

        ByteArrayInputStream bais = new ByteArrayInputStream(packet.getData(), 0, packet.getLength());
        ObjectInputStream ois = new ObjectInputStream(bais);
        Peticion peticion = (Peticion) ois.readObject();
        System.out.println(peticion);

        switch (peticion.getTipo()){
            case LISTAR:
                StringBuilder sb = new StringBuilder();
                listaServidorContactos.forEach(s -> sb.append(s.getNombre()).append(", ").append(s.getNumero()).append(" "));
                enviarRespuesta(socket, packet, sb.toString().trim());
                break;
            case MOSTRAR:
                StringBuilder sb2 = new StringBuilder();
                for (Contacto o : listaServidorContactos){
                    if (peticion.getNombre().equalsIgnoreCase(o.getNombre())){
                        sb2.append(o.getNombre()).append(", ").append(o.getNumero());
                    }
                }
                if (sb2.isEmpty()){
                    sb2.append("No hay ningun contacto con ese nombre");
                }
                enviarRespuesta(socket, packet, sb2.toString().trim());
                break;
        }


    }

    private static void enviarRespuesta(DatagramSocket socket, DatagramPacket packet, String datos) throws IOException {

        byte[] buffer = datos.getBytes();
        DatagramPacket packet1 = new DatagramPacket(buffer, buffer.length, packet.getAddress(), packet.getPort());
        socket.send(packet1);
    }
}
