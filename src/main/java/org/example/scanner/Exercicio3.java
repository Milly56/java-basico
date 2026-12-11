package org.example.scanner;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota da aluna: ");
        double nota = sc.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprovada.");
        } else if (nota >= 5) {
            System.out.println("Ficou de recuperação.");
        } else {
            System.out.println("Reprovada.");
        }

        sc.close();
    }
}
