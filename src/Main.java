//import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // meu comentário
        /*
        comentario em bloco
         */
        //Scanner scanner = new Scanner (System.in);
        var scanner = new Scanner (System.in);
        System.out.println("olá, informe o seu nome");
        var nome = scanner.next();
        System.out.println("olá, informe sua idade");
        var age = scanner.nextInt();

        //System.out.println("olá " + nome + "sua idade é " + age);
        System.out.printf("olá seu nomé %s e sua idade é %s \n" ,nome, age);
    }
}
