import modelo.Libro;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;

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

                    salida.println("(1) Listar Libros, (2) Consultar Libros, (3) salir");
                    salida.println(Servidor.variableDeCambio);
                    int caso;


                    try {
                        caso = Integer.parseInt(entrada.readLine());
                    } catch (NumberFormatException e) {
                        caso = 99;
                    }

                    switch (caso){
                        case 1:
                            List<Libro> laLista = servidor.listarLibros();
                            for (Libro l : laLista){
                                salida.println(l.getTitulo());
                            }
                            break;
                        case 2:
                            salida.println("Indica el nombre del libro a buscar");
                            salida.println(Servidor.variableDeCambio);

                            Libro libro = servidor.buscarLibro(entrada.readLine());
                            if (libro == null){
                                salida.println("Libro no encontrado");
                            } else {
                                salida.println(Servidor.variableDeObjeto);
                                salidaObj.writeObject(libro);
                                salidaObj.flush();
                            }
                            break;
                        case 3:
                            salida.println("Adios!");
                            salida.println(Servidor.variableDeStop);
                            return;
                        default:
                            salida.println("Opcion invalida");
                            break;
                    }
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }





    }
}
