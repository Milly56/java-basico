
package org.example.modulo_1;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EXERCÍCIO 1");

        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }

        System.out.println("\nEXERCÍCIO 2");

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Fim!");

        System.out.println("\nEXERCÍCIO 3");

        int numero = 5;

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        System.out.println("\nEXERCÍCIO 4");

        for (int i = 1; i <= 30; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("\nEXERCÍCIO 5");

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("Soma: " + soma);

        System.out.println("\nEXERCÍCIO 6");

        int contador = 1;

        while (contador <= 20) {
            System.out.println(contador);
            contador++;
        }

        System.out.println("\nEXERCÍCIO 7");

        int energia = 3;

        do {
            System.out.println("Jogando...");
            energia--;
        } while (energia > 0);

        System.out.println("Energia acabou!");

        System.out.println("\nMINI - TRIÂNGULO");

        System.out.print("Digite a altura do triângulo: ");
        int altura = sc.nextInt();

        for (int linha = 1; linha <= altura; linha++) {

            for (int coluna = 1; coluna <= linha; coluna++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}
