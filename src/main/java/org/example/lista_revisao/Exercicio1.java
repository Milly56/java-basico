package org.example.lista_revisao;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do lanche: ");
        String nome = sc.nextLine();

        System.out.print("Digite o valor do lanche: ");
        double valor = sc.nextDouble();

        double valorFinal = valor;
        if (valor > 30) {
            valorFinal -= 5;
        }

        System.out.printf(Locale.US, "O lanche " + nome + " custa R$ %.2f%n", valorFinal);
        sc.close();
    }
}
