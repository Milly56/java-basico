package org.example.hashmap;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

     
        HashMap<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 20);
        idades.put("Bia", 22);
        idades.put("Carla", 19);

        System.out.println("1. Idades: " + idades);
        System.out.println("Idade da Bia: " + idades.get("Bia"));

        HashMap<String, Double> produtos = new HashMap<>();
        produtos.put("café", 5.00);

        System.out.println("\n2. Produtos antes: " + produtos);
        System.out.println("Tamanho: " + produtos.size());

        produtos.put("café", 7.50);

        System.out.println("Produtos depois: " + produtos);
        System.out.println("Tamanho depois da alteração: " + produtos.size());

        HashMap<String, String> agenda = new HashMap<>();
        agenda.put("Ana", "8399999-1111");
        agenda.put("Bia", "8398888-2222");

        System.out.println("\n3. Agenda:");

        if (agenda.containsKey("Ana")) {
            System.out.println("Telefone da Ana: " + agenda.get("Ana"));
        } else {
            System.out.println("Ana não está na agenda.");
        }

        if (agenda.containsKey("Zoe")) {
            System.out.println("Telefone da Zoe: " + agenda.get("Zoe"));
        } else {
            System.out.println("Zoe não está na agenda.");
        }
        HashMap<String, Integer> estoque = new HashMap<>();
        estoque.put("Caderno", 10);
        estoque.put("Caneta", 25);

        System.out.println("\n4. Estoque do caderno: " + estoque.getOrDefault("Caderno", 0));
        System.out.println("Estoque da borracha: " + estoque.getOrDefault("Borracha", 0));
        System.out.println("Usando get para borracha: " + estoque.get("Borracha"));

        HashMap<String, Double> notas = new HashMap<>();
        notas.put("Ana", 8.5);
        notas.put("Bia", 9.0);
        notas.put("Carla", 7.5);

        System.out.println("\n5. Notas antes da remoção: " + notas);
        System.out.println("Quantidade de alunas: " + notas.size());

        notas.remove("Bia");

        System.out.println("Notas depois da remoção: " + notas);
        System.out.println("Quantidade de alunas: " + notas.size());
    }
}
