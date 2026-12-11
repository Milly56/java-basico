package org.example.excecoes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Excecao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade = 0;
        boolean entradaValida = true;

        System.out.print("Digite sua idade: ");
        try {
            idade = sc.nextInt();
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Digite um número.");
            entradaValida = false;
        }

        if (entradaValida) {
            System.out.println("Idade: " + idade);
        }

        sc.close();
    }
}
