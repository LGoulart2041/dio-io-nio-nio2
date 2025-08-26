import br.com.dio.persistence.FilePersistence;
import br.com.dio.persistence.IOFilePersistence;
import br.com.dio.persistence.NIO2FilePersistence;
import br.com.dio.persistence.NIOFilePersistence;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        FilePersistence persistence = new NIOFilePersistence("user.csv");
        System.out.println("=====================");
        System.out.println(persistence.write("Gabriel;gabriel@gmail.com;10/08/2000;"));
        System.out.println("=====================");
        System.out.println(persistence.write("Henrique;henrique@gmail.com;21/08/2010;"));
        System.out.println("=====================");
        System.out.println(persistence.write("Luan;luan@gmail.com;19/05/2000;"));
        System.out.println("=====================");
        System.out.println(persistence.write("Marcondes;marcondes@gmail.com;12/10/2000;"));
        System.out.println("=====================");
        System.out.println(persistence.findAll());
        System.out.println("=====================");
        System.out.println(persistence.replace("Marcondes;", "Goulart;goulart@gmail.com;16/01/2001;"));
        System.out.println("=====================");
        System.out.println(persistence.findAll());



    }
}