package org.example.scanner;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Oi " + nome + ", você tem " + idade
                + " anos e vai fazer " + (idade + 1) + " no próximo aniversário.");

        sc.close();
    }
}
