package org.example.modulo_1;

public class ArraysExercicios {

    public static void main(String[] args) {

        String[] nomes = {"Ana", "Bia", "Carla", "Duda", "Eva"};

        System.out.println("1. Primeiro nome: " + nomes[0]);
        System.out.println("Terceiro nome: " + nomes[2]);
        System.out.println("Último nome: " + nomes[nomes.length - 1]);

        int[] notas = {8, 6, 10, 7, 9};

        System.out.println("\n2. Notas:");

        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }

        int soma = 0;

        for (int nota : notas) {
            soma += nota;
        }

        double media = (double) soma / notas.length;

        System.out.println("\n3. Soma: " + soma);
        System.out.printf("Média: %.2f%n", media);

        int[] numeros = {12, 45, 8, 32, 20};

        int maior = numeros[0];

        for (int numero : numeros) {
            if (numero > maior) {
                maior = numero;
            }
        }

        System.out.println("\n4. Maior número: " + maior);

        int[] notas2 = {8, 5, 10, 4, 7};

        int quantidade = 0;

        for (int nota : notas2) {
            if (nota >= 7) {
                quantidade++;
            }
        }

        System.out.println("\n5. Quantidade de notas maiores ou iguais a 7: " + quantidade);

        String[] nomesBusca = {"Ana", "Bia", "Carla", "Duda", "Eva"};

        String nomeProcurado = "Carla";
        int posicao = -1;

        for (int i = 0; i < nomesBusca.length; i++) {
            if (nomesBusca[i].equals(nomeProcurado)) {
                posicao = i;
                break;
            }
        }

        if (posicao != -1) {
            System.out.println("\nMINI. Nome encontrado na posição: " + posicao);
        } else {
            System.out.println("\nMINI. O nome não está no array.");
        }
    }
}