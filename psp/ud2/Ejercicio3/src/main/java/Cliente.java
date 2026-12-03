import modelo.Libro;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Objects;
import java.util.Scanner;

public class Cliente {



    static void main(String[] args) {
        String respuesta = "";
        String variableDeStop = "CORTO";
        String variableDeObjeto = "OBJETO";
        String variableDeCambio = "CAMBIO";

        try (
                    Socket socket = new Socket("localhost", 8081);
                    PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    ObjectInputStream entradaObj = new ObjectInputStream(socket.getInputStream());
                    Scanner sc = new Scanner(System.in);

                    ) {

                while (true){
                    respuesta = "";
                    while (!Objects.equals(respuesta = entrada.readLine(), variableDeCambio)){
                        if (Objects.equals(respuesta, variableDeStop)){
                            return;
                        } else {
                            if (Objects.equals(respuesta, variableDeObjeto)){
                                Libro libro = (Libro) entradaObj.readObject();
                                System.out.println(libro.getTitulo() + " " + libro.getAutor() + " " + libro.getAno() +" "+ libro.getCategoria());
                            } else {
                                System.out.println(respuesta);
                            }
                        }
                    }

                    String envio = sc.nextLine();
                    salida.println(envio);


                }



            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }


    }

}
