
package org.example.modulo_1;

public class Variaveis {
    public static void main(String[] args) {

        System.out.println("EXERCÍCIO 1 - VARIÁVEIS");

        String nome = "Ana";
        int idade = 20;
        double altura = 1.65;
        boolean jaProgramou = true;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Já programou? " + jaProgramou);

        System.out.println("\nEXERCÍCIO 2 - CIDADE");

        String cidade = "Salvador";

        System.out.println("Eu moro em " + cidade + ".");

        System.out.println("\nEXERCÍCIO 3 - NOME COMPLETO");

        String primeiroNome = "Maria";
        String sobrenome = "Silva";

        System.out.println(primeiroNome + " " + sobrenome);

        System.out.println("\nEXERCÍCIO 4 - PREÇO");

        double preco = 29.90;

        System.out.printf("O produto custa R$ %.2f.%n", preco);

        System.out.println("\nEXERCÍCIO 5 - CARTEIRA");

        boolean temCarteira = true;

        System.out.println("Tem carteira? " + temCarteira);

        System.out.println("\nMINI - TROCAR VALORES");

        int a = 10;
        int b = 20;

        System.out.println("Antes da troca:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int auxiliar = a;
        a = b;
        b = auxiliar;

        System.out.println("Depois da troca:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
