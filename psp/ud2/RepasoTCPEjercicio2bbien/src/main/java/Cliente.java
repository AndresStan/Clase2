import modelo.Contacto;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Objects;
import java.util.Scanner;

public class Cliente {

    static void main(String[] args) {

        String variableDeCambio = "234589761230112873465";
        String variableDeParada = "234589761230112873422";
        String variableDeObjeto = "234589761230112873433";


        try (
                Socket socket = new Socket("localhost", 8081);
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                ObjectInputStream entradaObj = new ObjectInputStream(socket.getInputStream());
                Scanner sc = new Scanner(System.in);
                )
        {
            while (true){

                String devolucion;


                while (!Objects.equals(devolucion = reader.readLine(), variableDeCambio)){

                    if (devolucion.equals(variableDeParada)){
                        return;
                    }

                    if (devolucion.equals(variableDeObjeto)){
                        Contacto contacto = (Contacto) entradaObj.readObject();
                        System.out.println(contacto);
                    } else {
                        System.out.println(devolucion);

                    }

                }

                String respuesta = sc.nextLine();
                salida.println(respuesta);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }

}
