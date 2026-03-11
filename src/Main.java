import javax.swing.*;
import java.util.Scanner;

public class Main {

    // Metodo responsavel pela inicialização do projeto
    public static void main(String[] args) {
        //************* Exibir mensagem
        //System.out.println("Hello World!");

        //************* Variáveis
        //String nome = "Roberto";
        //int idade = 31;
        //double altura = 1.71;

        // Concatenação
        //System.out.println("Olá " + nome +", você tem " + idade + " anos.");

        //************* Console/Terminal
        //Scanner obj = new Scanner(System.in);

        // Obter o nome
        //System.out.println("Qual é o seu nome?");
        //String nome = obj.next();

        // Concatenação
        //System.out.println("Bom dia " + nome + "!");

        //*************Modal
        //String nome = JOptionPane.showInputDialog("Qual é o seu nome?");
        //JOptionPane.showMessageDialog(null, "Bom dia " + nome);

        //*************Constante
        //final String nome = "Jefferson";

        //************* Operadores
//        System.out.println(5 + 6);
//        System.out.println(8 - 3);
//        System.out.println(5 * 9);
//        System.out.println(10 / 2);
//        System.out.println(9 % 2);
//
//        System.out.println(10 > 9);  // Maior
//        System.out.println(10 >= 9); // Maior ou Igual
//        System.out.println(10 < 9);  // Menor
//        System.out.println(10 <= 9); // Menor ou Igual
//        System.out.println(10 == 9); // Igual
//        System.out.println(10 != 9); // Diferente
//
//        double media = 8;
//        int faltas = 10;
//        boolean aprovado = true;
//        System.out.println(media >= 7 && faltas <= 10);  // E
//        System.out.println(media >= 7 || faltas <= 10);  // OU
//        System.out.println(!aprovado);
// Negação

        //*************Condicional
//        int idade = 20;
//
//        if(idade >= 18)
//            System.out.printf("Maior de idade");
//        else
//            System.out.println("Menor de idade");


//        String nome = "Natália";
//        int idade = 18;
//
//        if(idade >= 18) {
//            System.out.println(nome + " é maior de idade!");
//            System.out.println("A idade da " + nome + " é de " + idade + " anos!");
//        }else {
//            System.out.println(nome + " é menor de idade!");
//            System.out.println("A idade de " + nome + " é de " + idade + " anos!");
//        }

        //*************Condicional - Estruturada
        double media = 8;

        if(media >= 7)
            System.out.println("Aprovado(a)");
        else if(media >= 5)
            System.out.println("Em Recuperação");
        else
            System.out.println("Reprovado(a)");

        //*************Condicional - Aninhada

        double media = 8.5;
        int faltas = 7;

        if(media <= 10) {

        }else {
            System.out.println("Reprovado(a) por faltas!");
        }







        }

    }

}