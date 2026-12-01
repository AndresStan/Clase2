import java.io.IOException;
import java.net.ServerSocket;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Servidor {

    static boolean[] estado = {true};
    static String variableDeStop = "CORTO";
    static String variableDeObjeto = "OBJETO";
    static String variableDeCambio = "CAMBIO";


    static void main(String[] args) {
        Servidor servidor = new Servidor();
        try (ServerSocket serverSocket = new ServerSocket(8081)) {
            System.out.println("Servidor inicializado en el puerto: " + serverSocket.getLocalPort() + " el " + LocalDateTime.now());
            while (estado[0]){

                new Thread(new ServidorThread(serverSocket.accept(), servidor)).start();

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }




}
