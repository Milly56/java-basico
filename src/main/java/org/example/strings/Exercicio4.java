package org.example.strings;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        System.out.println("A palavra aparece na frase? " + frase.contains(palavra));

        sc.close();
    }
}
