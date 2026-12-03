import java.io.IOException;
import java.net.ServerSocket;

public class Servidor {
    static void main(String[] args) {


        try (ServerSocket socket = new ServerSocket(8081)) {
            System.out.println("Servidor inicializado");

            while (true){

                new Thread(new ServidorThread(socket.accept())).start();

            }



        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
