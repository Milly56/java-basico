package org.example.strings;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome completo: ");
        String nome = sc.nextLine();

        System.out.println("Seu nome tem " + nome.length() + " caracteres, contando os espaços.");

        sc.close();
    }
}
