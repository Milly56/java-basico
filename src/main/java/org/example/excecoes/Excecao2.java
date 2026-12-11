package org.example.excecoes;

import java.util.Scanner;

public class Excecao2 {
    public static void main(String[] args) {
        int[] notas = {8, 6, 10, 7, 9};
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma posição do array (0 a 4): ");
        int posicao = sc.nextInt();

        try {
            System.out.println("Nota: " + notas[posicao]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("O array só vai de 0 a 4.");
        }

        sc.close();
    }
}
