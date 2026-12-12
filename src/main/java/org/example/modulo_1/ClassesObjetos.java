package org.example.modulo_1;

public class ClassesObjetos {

    public static void main(String[] args) {

        // 1. Crie um Pet e imprima sua ficha.
        Pet pet1 = new Pet();

        pet1.nome = "Mel";
        pet1.raca = "Poodle";
        pet1.peso = 5.5;

        System.out.println("=== PET 1 ===");
        System.out.println("Nome: " + pet1.nome);
        System.out.println("Raça: " + pet1.raca);
        System.out.println("Peso: " + pet1.peso + " kg");


        // 2. Crie dois pets e imprima as duas fichas.
        Pet pet2 = new Pet();

        pet2.nome = "Thor";
        pet2.raca = "Labrador";
        pet2.peso = 20.0;

        System.out.println("\n=== PET 2 ===");
        System.out.println("Nome: " + pet2.nome);
        System.out.println("Raça: " + pet2.raca);
        System.out.println("Peso: " + pet2.peso + " kg");


        // 3. Crie um Produto e calcule o valor total em estoque.
        Produto produto = new Produto();

        produto.nome = "Notebook";
        produto.preco = 2500.00;
        produto.quantidade = 4;

        double valorTotal = produto.preco * produto.quantidade;

        System.out.println("\n=== PRODUTO ===");
        System.out.println("Nome: " + produto.nome);
        System.out.println("Preço: R$ " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
        System.out.println("Valor total em estoque: R$ " + valorTotal);


        // 4. Crie uma Aluna e calcule sua média.
        Aluna aluna = new Aluna();

        aluna.nome = "Maria";
        aluna.nota1 = 8.0;
        aluna.nota2 = 9.0;
        aluna.media = (aluna.nota1 + aluna.nota2) / 2;

        System.out.println("\n=== ALUNA ===");
        System.out.println("Nome: " + aluna.nome);
        System.out.println("Nota 1: " + aluna.nota1);
        System.out.println("Nota 2: " + aluna.nota2);
        System.out.println("Média: " + aluna.media);


        // MINI. Crie três jogadoras e encontre a maior pontuação.
        Jogadora jogadora1 = new Jogadora();
        jogadora1.nome = "Ana";
        jogadora1.pontos = 25;

        Jogadora jogadora2 = new Jogadora();
        jogadora2.nome = "Bia";
        jogadora2.pontos = 40;

        Jogadora jogadora3 = new Jogadora();
        jogadora3.nome = "Carla";
        jogadora3.pontos = 32;

        Jogadora maior = jogadora1;

        if (jogadora2.pontos > maior.pontos) {
            maior = jogadora2;
        }

        if (jogadora3.pontos > maior.pontos) {
            maior = jogadora3;
        }

        System.out.println("\n=== JOGADORA COM MAIOR PONTUAÇÃO ===");
        System.out.println("Nome: " + maior.nome);
        System.out.println("Pontos: " + maior.pontos);
    }
}