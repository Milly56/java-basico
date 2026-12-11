package org.example.lista_revisao.exercicio6;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ano de nascimento: ");
        int ano = sc.nextInt();

        sc.nextLine();

        System.out.print("Digite o nome completo: ");
        String nome = sc.nextLine();

        System.out.println("O usuário " + nome + " nasceu em " + ano + ".");
        sc.close();
    }
}
