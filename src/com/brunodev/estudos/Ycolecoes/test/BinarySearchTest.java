package com.brunodev.estudos.Ycolecoes.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySearchTest {
    static void main(String[] args) {
        //Binary Search (Pesquisa Binária) irá fazer uma busca na lista que passarmos e irá retornar o índice do elemento na lista caso ele encontre o que estamos a procurar. Caso ele não encontre será retornado algo seguindo a seguinte regra: -(ponto de inserção) - 1, que é a posição que o elemento deveria estar para manter a lista ordenada. Para descobrirmos o ponto de inserção basta fazer -(resultado + 1).
        List<Integer> numeros = new ArrayList<>();
        numeros.add(2);
        numeros.add(0);
        numeros.add(4);
        numeros.add(3);

        //Devemos passar a lista já ordenada!
        //Index: 0,1,2,3
        //Value: 0,2,3,4
        Collections.sort(numeros);
        System.out.println(Collections.binarySearch(numeros, 2)); //Digamos que queremos encontrar o valor 2.

        System.out.println(Collections.binarySearch(numeros, 1)); //Digamos que queremos encontrar o valor 1. Sabemos que o número 1 não existe, então será retornado o ponto de inserção que o número 1 deveria ser inserido.
    }
}
