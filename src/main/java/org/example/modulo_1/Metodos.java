
package org.example.modulo_1;

public class Metodos {

    public static void mostrarBoasVindas() {
        System.out.println("Seja bem-vindo!");
    }

    public static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    public static int dobro(int numero) {
        return numero * 2;
    }

    public static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static int somar(int n1, int n2) {
        return n1 + n2;
    }

    public static int somar(int n1, int n2, int n3) {
        return n1 + n2 + n3;
    }

    public static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    public static void liberarEntrada(int idade) {
        if (ehMaiorDeIdade(idade)) {
            System.out.println("Pode entrar!");
        } else {
            System.out.println("Não pode entrar!");
        }
    }

    public static void main(String[] args) {

        mostrarBoasVindas();

        saudacao("Ana");
        saudacao("Maria");
        saudacao("João");

        System.out.println("Dobro: " + dobro(5));

        System.out.printf("Média: %.2f%n", calcularMedia(8.0, 9.0));

        if (ehPar(10)) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }

        System.out.println("Soma de dois números: " + somar(5, 3));
        System.out.println("Soma de três números: " + somar(5, 3, 2));

        liberarEntrada(20);
    }
}
