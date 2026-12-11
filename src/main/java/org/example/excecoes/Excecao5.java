package org.example.excecoes;

import java.util.Scanner;

public class Excecao5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        try {
            System.out.println("Resto da divisão: " + (100 % numero));
        } catch (ArithmeticException e) {
            System.out.println("Não dá pra dividir por zero.");
        }

        sc.close();
    }
}
