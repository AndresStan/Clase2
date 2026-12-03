import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Servidor {

    static void main(String[] args) {


        try (DatagramSocket socket = new DatagramSocket(8081)) {

            System.out.println("Servidor incializado en el puerto: " + socket.getPort());

            while (true){

                byte[] buffer = new byte[65507];

                DatagramPacket entrada = new DatagramPacket(buffer, 0, buffer.length);

            }


        } catch (SocketException e) {
            throw new RuntimeException(e);
        }


    }

}
