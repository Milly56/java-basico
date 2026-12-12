
package org.example.modulo_1;

public class Filme {

    String titulo;
    String genero;
    double nota;
    String classificacao;

    public void exibirFicha() {
        System.out.println("=== FICHA DO FILME ===");
        System.out.println("Título: " + titulo);
        System.out.println("Gênero: " + genero);
        System.out.println("Nota: " + nota);
        System.out.println("Classificação: " + classificacao);
    }
}
