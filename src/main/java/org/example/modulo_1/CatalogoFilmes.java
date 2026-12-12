package org.example.modulo_1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CatalogoFilmes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] titulos = new String[5];
        String[] generos = new String[5];
        double[] notas = new double[5];
        String[] classificacoes = new String[5];

        int contador = 0;
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n===== CATÁLOGO DE FILMES =====");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Listar filmes");
            System.out.println("3 - Buscar por título");
            System.out.println("4 - Estatísticas");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:

                        if (contador >= titulos.length) {
                            System.out.println("Catálogo cheio! Não é possível cadastrar mais filmes.");
                            break;
                        }

                        System.out.print("Digite o título do filme: ");
                        titulos[contador] = sc.nextLine();

                        System.out.print("Digite o gênero do filme: ");
                        generos[contador] = sc.nextLine().toUpperCase();

                        System.out.print("Digite a nota do filme: ");
                        notas[contador] = sc.nextDouble();
                        sc.nextLine();

                        if (notas[contador] >= 8) {
                            classificacoes[contador] = "Ótimo";
                        } else if (notas[contador] >= 5) {
                            classificacoes[contador] = "Bom";
                        } else {
                            classificacoes[contador] = "Ruim";
                        }

                        contador++;

                        System.out.println("Filme cadastrado com sucesso!");

                        break;

                    case 2:

                        if (contador == 0) {
                            System.out.println("Nenhum filme cadastrado.");
                        } else {

                            System.out.println("\n===== LISTA DE FILMES =====");

                            for (int i = 0; i < contador; i++) {

                                System.out.printf(
                                        "%d - %s | Gênero: %s | Nota: %.1f | Classificação: %s%n",
                                        i + 1,
                                        titulos[i],
                                        generos[i],
                                        notas[i],
                                        classificacoes[i]
                                );
                            }
                        }

                        break;

                    case 3:

                        if (contador == 0) {
                            System.out.println("Nenhum filme cadastrado.");
                            break;
                        }

                        System.out.print("Digite o título que deseja buscar: ");
                        String busca = sc.nextLine();

                        boolean encontrado = false;

                        for (int i = 0; i < contador; i++) {

                            if (titulos[i].equalsIgnoreCase(busca)) {

                                System.out.println("\nFilme encontrado!");
                                System.out.println("Título: " + titulos[i]);
                                System.out.println("Gênero: " + generos[i]);
                                System.out.printf("Nota: %.1f%n", notas[i]);
                                System.out.println("Classificação: " + classificacoes[i]);

                                encontrado = true;
                                break;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Filme não encontrado.");
                        }

                        break;

                    case 4:

                        if (contador == 0) {
                            System.out.println("Nenhum filme cadastrado para gerar estatísticas.");
                            break;
                        }

                        double soma = 0;
                        double maiorNota = notas[0];
                        String melhorFilme = titulos[0];
                        int filmesOtimos = 0;

                        for (int i = 0; i < contador; i++) {

                            soma += notas[i];

                            if (notas[i] > maiorNota) {
                                maiorNota = notas[i];
                                melhorFilme = titulos[i];
                            }

                            if (notas[i] >= 8) {
                                filmesOtimos++;
                            }
                        }

                        double media = soma / contador;

                        System.out.println("\n===== ESTATÍSTICAS =====");

                        System.out.printf("Média das notas: %.2f%n", media);
                        System.out.println("Melhor filme: " + melhorFilme);
                        System.out.println("Filmes ótimos: " + filmesOtimos + " de " + contador);

                        break;

                    case 5:

                        System.out.println("Saindo do catálogo...");

                        break;

                    default:

                        System.out.println("Opção inválida.");

                        break;
                }

            } catch (InputMismatchException e) {

                System.out.println("Digite apenas números!");
                sc.nextLine();

            }
        }

        sc.close();
    }
}