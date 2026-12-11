package org.example.excecoes;

public class Excecao4 {
    public static void main(String[] args) {
        String nome = null;

        try {
            System.out.println(nome.length());
        } catch (NullPointerException e) {
            System.out.println("O nome não foi preenchido.");
        }
    }
}
