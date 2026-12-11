package org.example.strings;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String primeiroNome = sc.nextLine();

        System.out.print("Digite de novo: ");
        String segundoNome = sc.nextLine();

        System.out.println("Os nomes são iguais? " + primeiroNome.equalsIgnoreCase(segundoNome));

        sc.close();
    }
}
