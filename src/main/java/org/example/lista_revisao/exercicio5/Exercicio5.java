package org.example.lista_revisao.exercicio5;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o nome do produto: ");
            Produto produto = new Produto();
            produto.nome = sc.nextLine();

            System.out.print("Digite o preço do produto: ");
            produto.preco = sc.nextDouble();
            sc.nextLine();

            if (produto.preco > 100) {
                System.out.println("Produto caro!");
            } else {
                System.out.println("Produto com preço acessível!");
            }
            System.out.printf(Locale.US, "Preço: R$ %.2f%n", produto.preco);
        }

        sc.close();
    }
}
