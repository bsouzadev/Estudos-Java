package com.brunodev.estudos.Ycolecoes.test;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListaArrayConversaoTest {
    static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);

        //Retorna um array de objetos.
        Object[] array = numeros.toArray();

        //Retorna um array de Integer (do tipo da lista).
        Integer[] listToArray = numeros.toArray(new Integer[0]);
        System.out.println(Arrays.toString(listToArray));

        System.out.println("===");

        //Digamos que agora tenhamos um array de inteiros e queremos converter para um arrayList
        Integer[] numerosArray = new Integer[3];
        numerosArray[0] = 1;
        numerosArray[1] = 2;
        numerosArray[2] = 3;

        //Temos essa opção, porém Arrays.asList cria um link com o array original (Se modificarmos o arrayList o array muda também).
        List<Integer> arrayToList = Arrays.asList(numerosArray);
        arrayToList.set(0, 12);
        System.out.println(arrayToList);
        System.out.println(Arrays.toString(numerosArray));

        System.out.println("===");

        //Temos essa segunda opção que nos permite alterar o arrayList sem mudar o array original.
        List<Integer> numerosList = new ArrayList<>(Arrays.asList(numerosArray));
        numerosList.add(15);
        System.out.println(numerosList);


        //Podemos criar uma ArrayLista das seguintes formas:
        List<Integer> list = Arrays.asList(1, 2, 3, 4);
        List<String> tres = Arrays.asList("2", "três");
        List<Integer> integers = List.of(13, 3, 2, 1, 4, 3);

    }
}
