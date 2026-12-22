package com.brunodev.estudos.Ycolecoes.test;

import java.util.ArrayList;
import java.util.List;

public class ListTest {
    static void main(String[] args) {
        //List é uma coleção ordenada.
        //Lista somente de ‘Strings’.
        //ArrayList é um array dinâmico que aumenta de tamanho sozinho conforme colocamos as coisas.
        List<String> nomes = new ArrayList<>(); //O tamanho dela por padrão é 10 (podemos definir um tamanho para ela dentro de ()). Se colocarmos 11 elementos dentro, ele duplica o tamanho, e assim por diante. Se já sabemos o total de elementos que vamos colocar dentro dela, podemos especificar logo de cara para evitar o redimensionamento do propio array.
        nomes.add("Bruno");

        for (String nome : nomes){
            System.out.println(nome);
        }

        System.out.println("===");
        for (int i = 0; i < nomes.size(); i++) { //.size retorna o tamanho da lista.
            System.out.println(nomes.get(i)); //pegando (retornando) o elemento das posições do array
        }
    }
}
