
package org.example.modulo_1;

public class Condicionais {
    public static void main(String[] args) {

        int idade = 20;

        if (idade >= 18) {
            System.out.println("Maior de idade.");
        } else {
            System.out.println("Menor de idade.");
        }

        int numero = 7;

        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }

        int numero1 = 15;
        int numero2 = 10;

        if (numero1 > numero2) {
            System.out.println(numero1 + " é o maior número.");
        } else if (numero2 > numero1) {
            System.out.println(numero2 + " é o maior número.");
        } else {
            System.out.println("Os números são iguais.");
        }

        double nota = 6.5;

        if (nota >= 7) {
            System.out.println("Aprovada.");
        } else if (nota >= 5) {
            System.out.println("Recuperação.");
        } else {
            System.out.println("Reprovada.");
        }

        int opcao = 2;

        switch (opcao) {
            case 1:
                System.out.println("Sabor escolhido: Chocolate.");
                break;
            case 2:
                System.out.println("Sabor escolhido: Morango.");
                break;
            case 3:
                System.out.println("Sabor escolhido: Baunilha.");
                break;
            default:
                System.out.println("Opção inválida.");
        }

        int idadePessoa = 65;
        double precoIngresso;

        if (idadePessoa < 12 || idadePessoa >= 60) {
            precoIngresso = 10.00;
        } else {
            precoIngresso = 25.00;
        }

        System.out.printf("Preço do ingresso: R$ %.2f%n", precoIngresso);

        double lado1 = 5;
        double lado2 = 5;
        double lado3 = 5;

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("Triângulo Equilátero.");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("Triângulo Isósceles.");
        } else {
            System.out.println("Triângulo Escaleno.");
        }
    }
}
