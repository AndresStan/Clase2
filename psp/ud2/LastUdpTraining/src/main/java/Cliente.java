import modelo.Peticion;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    void main(String[] args) {

        try (
                DatagramSocket socket = new DatagramSocket();
                Scanner sc = new Scanner(System.in);
                ) {

            while (true){

                InetAddress address = InetAddress.getByName("localhost");
                System.out.println("(1) Para listar, (2) Para mostrar, (3) Para salir");
                int caso;


                try {
                    caso = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    caso = 99;
                }
                Peticion peticion;
                switch (caso){
                    case 1:
                        peticion = new Peticion(Peticion.Tipo.LISTAR);
                       break;
                    case 2:
                        System.out.println("Indicame el nombre del contacto a buscar");
                        peticion = new Peticion(Peticion.Tipo.MOSTRAR, sc.nextLine());
                       break;
                    case 3:
                        System.out.println("Hasta luego!");
                        return;
                    default:
                        System.out.println("Opcion invalida");
                        continue;
                }

                enviarPeticion(socket, peticion, address);

                byte[] buffer = new byte[65507];
                DatagramPacket packet = new DatagramPacket(buffer, 0, buffer.length);
                socket.receive(packet);
                System.out.println(new String(packet.getData()).trim());


            }



        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    private void enviarPeticion(DatagramSocket socket, Peticion peticion, InetAddress address) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(peticion);
        oos.flush();
        byte[] datos = baos.toByteArray();
        DatagramPacket packet = new DatagramPacket(datos, datos.length, address, 8081);
        socket.send(packet);

    }

}
