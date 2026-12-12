
package org.example.modulo_1;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EXERCÍCIO 1 - QUANTIDADE DE CARACTERES");

        String nomeCompleto = "Maria Silva";

        System.out.println("Nome: " + nomeCompleto);
        System.out.println("Quantidade de caracteres: "
                + nomeCompleto.length());

        System.out.println("\nEXERCÍCIO 2 - MAIÚSCULO E MINÚSCULO");

        String nome = "Jamily";

        System.out.println("Maiúsculo: " + nome.toUpperCase());
        System.out.println("Minúsculo: " + nome.toLowerCase());

        System.out.println("\nEXERCÍCIO 3 - PRIMEIRA LETRA");

        String primeiroNome = "Ana";

        System.out.println("Primeira letra: " + primeiroNome.charAt(0));

        System.out.println("\nEXERCÍCIO 4 - BUSCAR PALAVRA");

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        if (frase.contains(palavra)) {
            System.out.println("A palavra aparece na frase.");
        } else {
            System.out.println("A palavra não aparece na frase.");
        }

        System.out.println("\nEXERCÍCIO 5 - COMPARAR NOMES");

        System.out.print("Digite o primeiro nome: ");
        String nome1 = sc.nextLine();

        System.out.print("Digite o segundo nome: ");
        String nome2 = sc.nextLine();

        if (nome1.equalsIgnoreCase(nome2)) {
            System.out.println("Os nomes são iguais.");
        } else {
            System.out.println("Os nomes são diferentes.");
        }

        System.out.println("\nEXERCÍCIO 6 - REMOVER ESPAÇOS");

        String nomeComEspacos = "   Maria Silva   ";

        String nomeFormatado = nomeComEspacos.trim().toUpperCase();

        System.out.println("Nome formatado: " + nomeFormatado);

        System.out.println("\nMINI - PRIMEIRA E ÚLTIMA LETRA");

        System.out.print("Digite uma palavra: ");
        String palavraMini = sc.nextLine();

        if (!palavraMini.isEmpty()) {

            char primeiraLetra = palavraMini.toLowerCase().charAt(0);

            char ultimaLetra = palavraMini.toLowerCase()
                    .charAt(palavraMini.length() - 1);

            if (primeiraLetra == ultimaLetra) {
                System.out.println("Começa e termina com a mesma letra.");
            } else {
                System.out.println("Começa e termina com letras diferentes.");
            }

        } else {
            System.out.println("Você não digitou uma palavra.");
        }

        sc.close();
    }
}
