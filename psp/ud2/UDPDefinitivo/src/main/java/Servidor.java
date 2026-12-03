import modelo.Peticion;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

    static void main(String[] args) {

        try (ExecutorService executorService = Executors.newCachedThreadPool();
             DatagramSocket socket = new DatagramSocket(8081)
        ) {
            System.out.println("Servidor inicializado");
           while (true){


               byte[] bytes = new byte[65507];
               DatagramPacket packet = new DatagramPacket(bytes, 0, bytes.length);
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


        ByteArrayInputStream bais = new ByteArrayInputStream(packet.getData(), 0, packet.getData().length);
        ObjectInputStream ois = new ObjectInputStream(bais);

        Peticion peticion = (Peticion) ois.readObject();

        switch (peticion.getTipo()){
            case LISTAR:
                    byte[] buffer3 = "Opcion 1 seleccionada".getBytes();
                    DatagramPacket packet1 = new DatagramPacket(buffer3, buffer3.length, packet.getAddress(), packet.getPort());
                    socket.send(packet1);

                    break;
            case MOSTRAR:
                    byte[] buffer4 = "Opcion 2 seleccionada".getBytes();
                    DatagramPacket packet2 = new DatagramPacket(buffer4, buffer4.length, packet.getAddress(), packet.getPort());
                    socket.send(packet2);
                break;
            case SALIR:
                break;
        }



    }

}
