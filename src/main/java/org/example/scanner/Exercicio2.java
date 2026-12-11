package org.example.scanner;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int primeiroNumero = sc.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int segundoNumero = sc.nextInt();

        System.out.println("Soma: " + (primeiroNumero + segundoNumero));
        System.out.println("Subtração: " + (primeiroNumero - segundoNumero));
        System.out.println("Multiplicação: " + (primeiroNumero * segundoNumero));

        if (segundoNumero == 0) {
            System.out.println("Divisão: indefinida (não é possível dividir por zero).");
            System.out.println("Resto: indefinido (não é possível dividir por zero).");
        } else {
            System.out.println("Divisão: " + ((double) primeiroNumero / segundoNumero));
            System.out.println("Resto: " + (primeiroNumero % segundoNumero));
        }

        sc.close();
    }
}
