import modelo.Contacto;

import java.io.*;
import java.net.Socket;

public class ServidorThread implements Runnable{

    private Socket socket;

    public ServidorThread(Socket accept) {
        this.socket = accept;
    }

    String variableDeCambio = "234589761230112873465";
    String variableDeParada = "234589761230112873422";
    String variableDeObjeto = "234589761230112873433";


    @Override
    public void run() {

        try
                (
                        PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                        ObjectOutputStream salidaObj = new ObjectOutputStream(socket.getOutputStream());
                )
        {


            while (true){

                salida.println("hola este es el menu elige 1 o lo que sea");
                salida.println(variableDeCambio);

                int caso;

                try {
                    caso = Integer.parseInt(entrada.readLine());
                } catch (NumberFormatException e) {
                    caso = 99;
                }

                switch (caso){
                    case 1:
                        salida.println("Nigi");
                        break;

                    default:
                        salida.println(variableDeObjeto);
                        salidaObj.writeObject(new Contacto("Andres", "643633410"));
                        break;
                }

            }





        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
