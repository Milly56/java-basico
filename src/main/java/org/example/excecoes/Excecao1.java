package org.example.excecoes;

import java.util.Scanner;

public class Excecao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro inteiro: ");
        int primeiro = sc.nextInt();

        System.out.print("Digite o segundo inteiro: ");
        int segundo = sc.nextInt();

        try {
            System.out.println("Resultado da divisão: " + (primeiro / segundo));
        } catch (ArithmeticException e) {
            System.out.println("Não dá pra dividir por zero.");
        }

        sc.close();
    }
}
