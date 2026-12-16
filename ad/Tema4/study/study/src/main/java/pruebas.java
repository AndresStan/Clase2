import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class pruebas {

    static void main(String[] args) throws IOException {

        String texto = Files.readString(Path.of("src/main/java/media/texto.txt"));

        String[] palabras = texto.split(" ");
        for (String a : palabras){
            System.out.println(a);
        }

    }

}
