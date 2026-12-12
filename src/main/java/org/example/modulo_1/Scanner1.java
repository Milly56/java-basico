
package org.example.modulo_1;

import java.util.Scanner;

public class Scanner1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EXERCÍCIO 1 - SAUDAÇÃO");

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Olá, " + nome + "!");

        System.out.println("\nEXERCÍCIO 2 - IDADE");

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("No próximo aniversário você fará "
                + (idade + 1) + " anos.");

        System.out.println("\nEXERCÍCIO 3 - SOMA");

        System.out.print("Digite o primeiro número: ");
        double numero1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double numero2 = sc.nextDouble();

        double soma = numero1 + numero2;

        System.out.println("Resultado da soma: " + soma);

        System.out.println("\nEXERCÍCIO 4 - ALTURA E PESO");

        System.out.print("Digite sua altura (ex: 1,65): ");
        double altura = sc.nextDouble();

        System.out.print("Digite seu peso (ex: 60,5): ");
        double peso = sc.nextDouble();

        System.out.printf("Sua altura é %.2f metros e seu peso é %.1f kg.%n",
                altura, peso);

        System.out.println("\nMINI - FICHA PESSOAL");

        System.out.print("Digite sua idade: ");
        int idadePessoa = sc.nextInt();

        sc.nextLine();

        System.out.print("Digite seu nome: ");
        String nomePessoa = sc.nextLine();

        System.out.print("Digite sua cidade: ");
        String cidade = sc.nextLine();

        System.out.println("\n=== FICHA PESSOAL ===");
        System.out.println("Nome: " + nomePessoa);
        System.out.println("Idade: " + idadePessoa + " anos");
        System.out.println("Cidade: " + cidade);

        sc.close();
    }
}
