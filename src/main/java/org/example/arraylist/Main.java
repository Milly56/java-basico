package org.example.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        ArrayList<String> nomes1 = new ArrayList<>();

        nomes1.add("Ana");
        nomes1.add("Bia");
        nomes1.add("Carla");

        System.out.println("1. Lista de nomes: " + nomes1);


        ArrayList<String> frutas = new ArrayList<>(
                Arrays.asList("Maçã", "Banana", "Uva", "Laranja")
        );

        System.out.println("\n2. Primeira fruta: " + frutas.get(0));
        System.out.println("Última fruta: " + frutas.get(frutas.size() - 1));
        System.out.println("Quantidade de frutas: " + frutas.size());


        ArrayList<String> nomes2 = new ArrayList<>(
                Arrays.asList("Ana", "Bia", "Carla", "Duda")
        );

        System.out.println("\n3. Lista antes da alteração: " + nomes2);

        nomes2.set(2, "Fernanda");

        System.out.println("Lista depois da alteração: " + nomes2);

        ArrayList<String> cidades = new ArrayList<>(
                Arrays.asList("João Pessoa", "Recife", "Natal", "Fortaleza")
        );

        cidades.remove(1);

        System.out.println("\n4. Cidades restantes: " + cidades);
        System.out.println("Quantidade de cidades: " + cidades.size());

        ArrayList<String> nomes3 = new ArrayList<>(
                Arrays.asList("Ana", "Bia", "Carla", "Duda", "Eva", "Flora")
        );

        System.out.println("\n5. Lista de nomes:");

        for (int i = 0; i < nomes3.size(); i++) {
            System.out.println(i + ": " + nomes3.get(i));
        }


        ArrayList<String> nomes4 = new ArrayList<>(
                Arrays.asList("Ana", "Bia", "Carla", "Duda", "Eva")
        );

        System.out.println("\n6. Lista disponível: " + nomes4);
        System.out.print("Digite um nome para procurar: ");
        String nomeProcurado = scanner.nextLine();

        if (nomes4.contains(nomeProcurado)) {
            int posicao = nomes4.indexOf(nomeProcurado);
            System.out.println(nomeProcurado + " está na lista, na posição " + posicao + ".");
        } else {
            System.out.println(nomeProcurado + " não está na lista.");
        }

        scanner.close();
    }
}
