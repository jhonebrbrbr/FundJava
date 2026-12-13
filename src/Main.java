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
        
       /*
       System.out.println("olá, informe o seu nome");
        var nome = scanner.next();
        System.out.println("olá, informe sua idade");
        var age = scanner.nextInt();

        //System.out.println("olá " + nome + "sua idade é " + age);
        System.out.printf("olá seu nomé %s e sua idade é %s \n" ,nome, age);
            */
        /*
        var number = 1L; // 1L elimina a necessidade de especificar o tipo long
        var numberFloat = 1F; // mesmo caso acima porem para float
        var palavra = 'a'; // aspas simples indica
        // que é char, aspas duplas "a" string   
        
        var simnao = true; // para tipo booleano
        // atentar se para letras maiusculas e minusculas
            */
        
        // operador boleano e resultado de igualdade:

       /* System.out.println("Quanto é 2+2?");
        var result = scanner.nextInt();
        var isRight = result == 4; // == igualdade != diferente
        // ! antes de variavel boleana inverte a logia
        // se falso vira verdadeirao, se verdadeiro vira falso
        // operador || ou
        // podendo ser feita na propria variavel sem if
        System.out.printf("O Resultado é 4"
        + " você acertou? %s", isRight);
        */
       /*System.out.println("Informe o primeiro numero?");
       var valor1 = scanner.nextInt();
       System.out.println("Informe o Segundo numero?");
       var valor2 = scanner.nextInt();*/
       //System.out.printf("\n %s + %s = %s \n, a raiz da soma é %S", valor1, valor2, valor1+valor2, 
       // Math.sqrt(valor1+valor2)
       // );
        //System.out.printf("\n %s + %s = %s \n, a potenciação dos dois numeros é %S", valor1, valor2, valor1+valor2, 
        //Math.pow(valor1,valor2)
       //);
       //operadores bitwise
       var value1 = -8; var value2 = 8;
       var result = value1 >> value2;
       var binaryResult = Integer.toBinaryString(result);
       var binary1 = Integer.toBinaryString(value1); 
       var binary2 = Integer.toBinaryString(value2);
    
       
       System.out.printf("\nPrimeiro numero da operação %s (representação binária) %s ", value1, binary1);
       System.out.printf("\nSegundo numero da operação %s (representação binária) %s ", value2, binary2);
       System.out.printf("\n%s >> %s = %s (representacao binaria) %s", value1, value2, result, binaryResult);

      
    

      /* System.out.printf("\nTerceiro numero da operação ");
       System.out.printf("\nQuarto numero da operação ");*/

    }
}
