import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.Objects;
import java.util.Scanner;

public class Cliente {

    static void main(String[] args) throws UnknownHostException {


           InetAddress addressServidor = InetAddress.getByName("localhost");
           Scanner sc = new Scanner(System.in);


           try (DatagramSocket socket = new DatagramSocket()) {

               while (true){
                   System.out.println("(1) Para listar, (2) Para mostrar, (3) para salir");
                   String respuesta = sc.nextLine();

                   int caso;
                   try {
                       caso = Integer.parseInt(respuesta);
                   } catch (NumberFormatException e) {
                       caso = 99;
                   }

                   Peticion peticion;

                   switch (caso) {
                       case 1:
                           peticion = new Peticion(Peticion.Tipo.LISTAR);
                           enviarPeticion(socket, peticion, addressServidor);
                           break;

                       case 2:
                           System.out.println("Dime el nombre del Contacto a buscar");
                           String contacto = sc.nextLine();
                           peticion = new Peticion(Peticion.Tipo.MOSTRAR, contacto);
                           enviarPeticion(socket, peticion, addressServidor);
                           break;

                       case 3:
                           System.out.println("Hasta luego!");
                           return;


                       default:
                           System.out.println("Opcion invalida");
                           continue;

                   }

                   byte[] datos = new byte[65507];
                   DatagramPacket packet = new DatagramPacket(datos, 0, datos.length);
                   socket.receive(packet);
                   System.out.println(new String(packet.getData()).trim());








               }



           } catch (IOException e) {
               throw new RuntimeException(e);
           }


    }

    private static void enviarPeticion(DatagramSocket socket, Peticion peticion, InetAddress address) throws IOException {
        byte[] buffer = new byte[65507];
        ByteArrayOutputStream baos = new ByteArrayOutputStream(buffer.length);
        ObjectOutputStream ous = new ObjectOutputStream(baos);
        ous.writeObject(peticion);
        ous.flush();
        buffer = baos.toByteArray();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 8081);
        socket.send(packet);
    }



}
