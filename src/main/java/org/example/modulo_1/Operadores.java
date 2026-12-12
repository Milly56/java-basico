
package org.example.modulo_1;

public class Operadores {
    public static void main(String[] args) {

        int a = 15;
        int b = 4;

        System.out.println("EXERCÍCIO 1 - OPERAÇÕES MATEMÁTICAS");

        System.out.println("Soma: " + (a + b));
        System.out.println("Subtração: " + (a - b));
        System.out.println("Multiplicação: " + (a * b));
        System.out.println("Divisão: " + (a / b));
        System.out.println("Resto: " + (a % b));

        System.out.println("\nEXERCÍCIO 2 - SALDO");

        double saldo = 1000;

        saldo += 250;
        saldo -= 380;

        System.out.println("Saldo final: R$ " + saldo);

        System.out.println("\nEXERCÍCIO 3 - COMPARAÇÕES");

        int numero1 = 10;
        int numero2 = 10;

        System.out.println("Igual (==): " + (numero1 == numero2));
        System.out.println("Diferente (!=): " + (numero1 != numero2));
        System.out.println("Maior (>): " + (numero1 > numero2));
        System.out.println("Maior ou igual (>=): " + (numero1 >= numero2));

        System.out.println("\nEXERCÍCIO 4 - OPERADOR LÓGICO");

        int idade = 20;
        boolean temCarteira = true;

        System.out.println("Pode dirigir: " + (idade >= 18 && temCarteira));

        System.out.println("\nEXERCÍCIO 5 - RESTO DA DIVISÃO");

        int numero = 9;

        System.out.println("Resto de " + numero + " por 2: " + (numero % 2));

        System.out.println("\nEXERCÍCIO 6 - COMPRA");

        int quantidade = 3;
        double preco = 5.50;

        double total = quantidade * preco;

        System.out.printf("Total da compra: R$ %.2f%n", total);

        System.out.println("\nMINI - DIVISIBILIDADE");

        int valor = 15;

        boolean divisivelPor3 = valor % 3 == 0;
        boolean divisivelPor5 = valor % 5 == 0;

        System.out.println("É divisível por 3 e por 5? "
                + (divisivelPor3 && divisivelPor5));
    }
}
