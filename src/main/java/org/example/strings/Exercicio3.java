package org.example.strings;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        if (nome.isEmpty()) {
            System.out.println("O nome está vazio; não há primeira letra.");
        } else {
            System.out.println("A primeira letra é: " + nome.charAt(0));
        }

        sc.close();
    }
}
