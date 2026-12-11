package org.example.hashset;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        HashSet<String> nomes = new HashSet<>();

        nomes.add("Ana");
        nomes.add("Bia");
        nomes.add("Carla");
        nomes.add("Ana");

        System.out.println("1. Conjunto de nomes: " + nomes);
        System.out.println("Tamanho do conjunto: " + nomes.size());

        HashSet<String> cores = new HashSet<>();

        cores.addAll(Arrays.asList("azul", "verde", "amarelo", "vermelho"));

        System.out.println("\n2. Conjunto de cores: " + cores);

        if (cores.contains("verde")) {
            System.out.println("A cor verde está no conjunto.");
        } else {
            System.out.println("A cor verde não está no conjunto.");
        }


        ArrayList<String> listaNomes = new ArrayList<>(
                Arrays.asList("Ana", "Bia", "Ana", "Carla", "Bia")
        );

        HashSet<String> nomesSemRepeticao = new HashSet<>(listaNomes);

        System.out.println("\n3. ArrayList original: " + listaNomes);
        System.out.println("HashSet sem repetidos: " + nomesSemRepeticao);


        HashSet<String> cpfs = new HashSet<>();

        cpfs.add("123.456.789-00");
        cpfs.add("987.654.321-00");
        cpfs.add("111.222.333-44");

        System.out.println("\n4. CPFs antes da remoção: " + cpfs);

        cpfs.remove("987.654.321-00");

        System.out.println("CPFs depois da remoção: " + cpfs);
        System.out.println("Tamanho do conjunto: " + cpfs.size());
        HashSet<String> frutas = new HashSet<>();

        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Uva");

        System.out.println("\n5. Frutas:");

        for (String fruta : frutas) {
            System.out.println(fruta);
        }
        HashSet<String> conjuntoVazio = new HashSet<>();

        System.out.println("\n6. Está vazio? " + conjuntoVazio.isEmpty());

        conjuntoVazio.add("Primeiro valor");

        System.out.println("Está vazio depois de adicionar? " + conjuntoVazio.isEmpty());
    }
}
