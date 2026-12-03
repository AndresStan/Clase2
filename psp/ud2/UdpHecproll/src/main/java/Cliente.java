import modelo.Contacto;
import modelo.Peticion;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    static boolean seguir = true;

    void main(String[] args) {

        try(
                DatagramSocket socket = new DatagramSocket();
                Scanner sc = new Scanner(System.in);
                ) {
            socket.setSoTimeout(5000);
            while (seguir){

                InetAddress address = InetAddress.getByName("localhost");

                System.out.println("(1) Para mostrar todos los contactos, (2) Para buscar por nombre, (3) Para salir, (4) Para Apagar el servidor, (5 Añadir contactos)");

                int caso;
                try {
                    caso = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    caso = 99;
                }

                Peticion peticion = new Peticion();

                switch (caso) {

                    case 1:
                        peticion = new Peticion(Peticion.Tipo.LISTAR);
                        break;
                    case 2:
                        System.out.println("Indica el nombre del Contacto a buscar");
                        peticion = new Peticion(Peticion.Tipo.BUSCAR, sc.nextLine());
                        break;
                    case 3:
                        System.out.println("Hasta luego!");
                        return;
                    case 4:
                        System.out.println("Peticion de apagado enviada.");
                        peticion = new Peticion(Peticion.Tipo.APAGAR);
                        enviarPeticion(peticion, socket, address);
                        return;
                    case 5:
                        System.out.println("Dime el nombre del contacto");
                        String nombre = sc.nextLine();
                        System.out.println("Dime el telefono del contacto");
                        String telefono = sc.nextLine();
                        Contacto contacto = new Contacto(nombre, telefono);
                        peticion = new Peticion(Peticion.Tipo.OBJETO, contacto);
                        break;
                    default:
                        System.out.println("Opcion invalida");
                        continue;
                }

                enviarPeticion(peticion, socket, address);
                byte[] buffer = new byte[65507];
                DatagramPacket packet = new DatagramPacket(buffer, 0,buffer.length);
                socket.receive(packet);
                System.out.println(new String(packet.getData()).trim());

            }

        } catch (SocketTimeoutException s){
            System.out.println("El servidor a tardado mucho en responder");
            System.out.println("Saliendo...");
            seguir = false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void enviarPeticion(Peticion peticion, DatagramSocket socket, InetAddress address) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(peticion);
        byte[] datos = baos.toByteArray();
        DatagramPacket packet = new DatagramPacket(datos, datos.length, address, 8081);
        socket.send(packet);

    }

}
