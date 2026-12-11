package org.example.metodos;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = sc.nextDouble();

        double media = Utilidades.calcularMedia(n1, n2);
        System.out.printf(Locale.US, "Média: %.2f%n", media);

        sc.close();
    }
}
