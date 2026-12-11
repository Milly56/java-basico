package org.example.metodos;

public class Utilidades {
    public static void saudar(String nome) {
        System.out.println("Olá, " + nome + "! Tudo bem?");
    }

    public static int dobro(int numero) {
        return numero * 2;
    }

    public static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    public static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    public static int somar(int primeiro, int segundo) {
        return primeiro + segundo;
    }

    public static int somar(int primeiro, int segundo, int terceiro) {
        return primeiro + segundo + terceiro;
    }

    public static double somar(double primeiro, double segundo) {
        return primeiro + segundo;
    }

    public static void saudacao() {
        System.out.println("Olá!");
    }

    public static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }
}
