package org.example.modulo_1;

public class ConcatenacaoPrintf {

    public static void main(String[] args) {

        String nome = "Ana";
        int idade = 28;

        System.out.println(nome + " tem " + idade + " anos.");

        double nota1 = 8.0;
        double nota2 = 7.0;

        double media = (nota1 + nota2) / 2;

        System.out.printf("Média: %.2f%n", media);


        double preco = 19.9;

        System.out.printf("Preço: R$ %.2f%n", preco);

        String nomePessoa = "Maria";
        int idadePessoa = 25;
        double altura = 1.65;

        System.out.printf(
                "Nome: %s | Idade: %d anos | Altura: %.2f m%n",
                nomePessoa, idadePessoa, altura
        );

        String produto1 = "Caderno";
        double preco1 = 15.50;

        String produto2 = "Caneta";
        double preco2 = 3.50;

        String produto3 = "Mochila";
        double preco3 = 80.00;

        double total = 0;

        total += preco1;
        total += preco2;
        total += preco3;

        System.out.println("\n========== RECIBO ==========");

        System.out.printf("%-15s R$ %7.2f%n", produto1, preco1);
        System.out.printf("%-15s R$ %7.2f%n", produto2, preco2);
        System.out.printf("%-15s R$ %7.2f%n", produto3, preco3);

        System.out.println("----------------------------");
        System.out.printf("%-15s R$ %7.2f%n", "TOTAL", total);

        System.out.println("============================");
    }
}