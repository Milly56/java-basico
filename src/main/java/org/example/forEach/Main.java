package org.example.forEach;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] nomes = {"Ana", "Maria", "João", "Fernanda"};

        System.out.println("1. Nomes usando for-each:");

        for (String nome : nomes) {
            System.out.println(nome);
        }

        ArrayList<Double> listaNotas = new ArrayList<>(
                Arrays.asList(8.0, 7.5, 9.0, 6.5, 10.0)
        );

        System.out.println("\n2. Notas usando for-each:");

        for (double nota : listaNotas) {
            System.out.println(nota);
        }

        int[] notasArray = {8, 6, 10, 7};
        int soma = 0;

        for (int nota : notasArray) {
            soma += nota;
        }

        double media = (double) soma / notasArray.length;

        System.out.println("\n3. Soma das notas: " + soma);
        System.out.println("Média das notas: " + media);
        String[] nomesParaContar = {"Ana", "Mariana", "João", "Fernanda", "Lucas", "Beatriz"};
        int quantidade = 0;

        for (String nome : nomesParaContar) {
            if (nome.length() > 5) {
                quantidade++;
            }
        }

        System.out.println("\n4. Quantidade de nomes com mais de cinco letras: " + quantidade);

        System.out.println("\n5. Nomes usando for normal:");

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
