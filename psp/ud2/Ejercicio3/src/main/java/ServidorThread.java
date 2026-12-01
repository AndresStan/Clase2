import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class ServidorThread implements Runnable{

    Socket socket;
    Servidor servidor;

    public ServidorThread(Socket socket, Servidor servidor) {
        this.socket = socket;
        this.servidor = servidor;
    }

    @Override
    public void run() {
        System.out.println("Conexion establecida");
            try (

                    PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    ObjectOutputStream salidaObj = new ObjectOutputStream(socket.getOutputStream())

                    ) {

                while (true){

                    salida.println("(1) Listar Libros, (2) Consultar Libros");
                    salida.println(Servidor.variableDeCambio);
                    int caso;


                    try {
                        caso = Integer.parseInt(entrada.readLine());
                    } catch (NumberFormatException e) {
                        caso = 99;
                    }

                    switch (caso){
                        case 1:
                            break;
                        case 2:
                            break;
                        default:
                            break;
                    }
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }





    }
}
