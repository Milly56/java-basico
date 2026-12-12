
package org.example.modulo_1;

import java.util.Scanner;

public class Excecoes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("EXERCÍCIO 1 - DIVISÃO");

            System.out.print("Digite o primeiro número: ");
            double numero1 = sc.nextDouble();

            System.out.print("Digite o segundo número: ");
            double numero2 = sc.nextDouble();

            double resultado = numero1 / numero2;

            if (numero2 == 0) {
                throw new ArithmeticException("Não é possível dividir por zero.");
            }

            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        double[] notas = {8.0, 7.5, 9.0, 6.0, 10.0};

        try {
            System.out.println("\nEXERCÍCIO 2 - ARRAY DE NOTAS");

            System.out.print("Digite uma posição de 0 a 4: ");
            int posicao = sc.nextInt();

            System.out.println("Nota: " + notas[posicao]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: posição inválida do array.");
        }

        try {
            System.out.println("\nEXERCÍCIO 3 - IDADE");

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            System.out.println("Idade: " + idade);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: digite uma idade usando números.");
            sc.nextLine();
        }

        try {
            System.out.println("\nEXERCÍCIO 4 - NOME");

            String nome = null;

            System.out.println("Quantidade de letras: " + nome.length());

        } catch (NullPointerException e) {
            System.out.println("Erro: o nome está nulo.");
        }

        try {
            System.out.println("\nEXERCÍCIO 5 - ARRAY DE NOMES");

            String[] nomes = {"Ana", "Maria", "João"};

            System.out.println("Nome: " + nomes[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: essa posição não existe no array.");
        }

        System.out.println("\nO programa continua funcionando.");

        // MINI - Um try e três catch.
        System.out.println("\nMINI - TRÊS CATCH");

        try {
            System.out.print("Digite um número: ");
            double n1 = sc.nextDouble();

            System.out.print("Digite outro número: ");
            double n2 = sc.nextDouble();

            System.out.println("Resultado da divisão: " + (n1 / n2));

            int[] valores = {10, 20, 30};

            System.out.print("Digite uma posição do array: ");
            int posicao = sc.nextInt();

            System.out.println("Valor: " + valores[posicao]);

        } catch (ArithmeticException e) {
            System.out.println("Erro: divisão por zero.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: posição inválida do array.");

        } catch (Exception e) {
            System.out.println("Erro: ocorreu uma exceção inesperada.");
        }

        sc.close();
    }
}
