import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {
    List<Contacto> listContactos;

    void main(String[] args) {

        listContactos = new ArrayList<>(Arrays.asList(
                new Contacto("Andres", "643633410"),
                new Contacto("Luis", "616616616")
        ));

            ExecutorService executorService = Executors.newCachedThreadPool();

            try (DatagramSocket socket = new DatagramSocket(8081)) {

                System.out.println("Servidor inicializado");

                while (true){


                      byte[] buffer = new byte[65507];
                      DatagramPacket packet = new DatagramPacket(buffer,0, buffer.length);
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

    public void procesarPeticion(DatagramSocket socket, DatagramPacket packet) throws IOException, ClassNotFoundException {

            byte[] buffer = packet.getData();
            ByteArrayInputStream bais = new ByteArrayInputStream(buffer, 0, buffer.length);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Peticion peticion = (Peticion) ois.readObject();

            switch (peticion.getTipo()){
                case LISTAR:
                    StringBuilder listaContacto = new StringBuilder();
                    listContactos.forEach(s -> listaContacto.append(s));
                    devolver(listaContacto.toString(), packet, socket);

                    break;
                case MOSTRAR:

                    break;
                case SALIR:

            }

        System.out.println(peticion);
    }

    private void devolver(String string, DatagramPacket packet, DatagramSocket socket) throws IOException {
        byte[] buffer;
        buffer = string.getBytes();
        DatagramPacket packet1 = new DatagramPacket(buffer, buffer.length, packet.getAddress(), packet.getPort());
        socket.send(packet1);


    }

}
