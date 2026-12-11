package org.example.lista_revisao.exercicio4;

public class Exercicio4 {
    static void main() {
        Pet cachorro = new Pet("Lola","Pastor Alemão", 23.4);
        Pet gato = new Pet("Leticia","Persa",45.3);


        System.out.println("O nome do meu cachorro:" + cachorro.nome + " ,raca do meu cachorro é:"+ cachorro.raca + " ,peso do meu cachorro é: "+ cachorro.peso);
        System.out.println("O nome da minha gata é: "+ gato.nome + " ,raca da minha gata é: " + gato.raca + " ,peso da minha gata é: " + gato.peso);

    }
}
