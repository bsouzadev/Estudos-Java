package com.brunodev.estudos.Ycolecoes.test;

import java.util.ArrayList;
import java.util.List;

public class ListTest {
    static void main(String[] args) {
        //List é uma coleção ordenada.
        //ArrayList é um array dinâmico que aumenta de tamanho sozinho conforme colocamos as coisas.
        List<String> nomes = new ArrayList<>(); //O tamanho dela por padrão é 10 (podemos definir um tamanho para ela dentro de ()). Se colocarmos 11 elementos dentro, ele duplica o tamanho, e assim por diante. Se já sabemos o total de elementos que vamos colocar dentro dela, podemos especificar para evitar o redimensionamento do propio array.

        nomes.add("Bruno");
        nomes.add("Afonso");
        //nomes.remove(1); se pode remover pelo índice ou pelo objeto.

        List<String> nomes2 = new ArrayList<>();
        nomes2.add("Souza");
        nomes2.add("Santos");

        nomes.addAll(nomes2); //Juntando a lista nomes2 na lista nome.

        System.out.println("=== Mostrando o conteúdo da Lista usando forEach ===");
        for (String nome : nomes){
            System.out.println(nome);
        }

        System.out.println("=== Mostrando o conteúdo da Lista usando for ===");
        for (int i = 0; i < nomes.size(); i++) { //.size retorna o tamanho da lista.
            System.out.println(nomes.get(i)); //pegando (retornando) o elemento das posições do array
        }

        System.out.println(nomes);
    }
}
