package org.example.excecoes;

public class Excecao6 {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carla"};

        try {
            System.out.println(nomes[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Essa posição não existe.");
        }

        System.out.println("O programa continua funcionando.");
    }
}
