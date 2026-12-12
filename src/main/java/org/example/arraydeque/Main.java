package org.example.arraydeque;

import java.util.ArrayDeque;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ArrayDeque<String> fila1 = new ArrayDeque<>();
        fila1.add("Ana");
        fila1.add("Bia");
        fila1.add("Carla");

        System.out.println("1. Fila: " + fila1);
        System.out.println("Quantidade de pessoas: " + fila1.size());

        ArrayDeque<String> fila2 = new ArrayDeque<>();
        fila2.addAll(Arrays.asList("Pedro", "Lucas", "Mariana"));

        System.out.println("\n2. Próximo da fila: " + fila2.peek());
        System.out.println("Fila depois do peek: " + fila2);


        String pessoaAtendida = fila2.poll();

        System.out.println("\n3. Pessoa atendida: " + pessoaAtendida);
        System.out.println("Fila depois do poll: " + fila2);


        ArrayDeque<String> fila3 = new ArrayDeque<>();
        fila3.addAll(Arrays.asList("João", "Maria", "José"));

        System.out.println("\n4. Atendimento da fila:");

        while (!fila3.isEmpty()) {
            System.out.println("Atendendo: " + fila3.poll());
        }

        System.out.println("Fila vazia!");


        ArrayDeque<String> fila4 = new ArrayDeque<>();
        fila4.addAll(Arrays.asList("Ana", "Bia", "Carla"));

        System.out.println("\n5. Bia está na fila? " + fila4.contains("Bia"));
        System.out.println("Zoe está na fila? " + fila4.contains("Zoe"));

        ArrayDeque<String> fila5 = new ArrayDeque<>();

        System.out.println("\n6. Verificação da fila vazia:");

        if (fila5.isEmpty()) {
            System.out.println("Não tem ninguém na fila.");
        } else {
            System.out.println("Próximo: " + fila5.peek());
        }

        fila5.add("Fernanda");

        if (fila5.isEmpty()) {
            System.out.println("Não tem ninguém na fila.");
        } else {
            System.out.println("Próximo: " + fila5.peek());
        }
    }
}
