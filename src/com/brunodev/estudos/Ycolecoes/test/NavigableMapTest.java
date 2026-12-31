package com.brunodev.estudos.Ycolecoes.test;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapTest {
    static void main(String[] args) {
        //Aqui é a mesma coisa que NavigableSet, porém precisamos que a chave tenha Comparable ou precisamos de passar um comparator.
        NavigableMap<String, String> map = new TreeMap<>(); //TreeMap irá ordenar pela chave.
        map.put("A", "Letra A");
        map.put("D", "Letra D");
        map.put("B", "Letra B");
        map.put("C", "Letra C");
        map.put("E", "Letra E");

        for (String a : map.keySet()){
            System.out.println(a + ": " + map.get(a));
        }

        //Alguns metodos:
        System.out.println(map.headMap("C")); //Retorna todo mundo que vem antes da letra C. Podemos colocar True no parametro ai irá retornar todo mundo que vem antes da letra C incluindo o C.

        //metodos para comparação baseado no objeto que passamos (Compara de acordo com o comparable ou comparator).
        //lower retorna o que é menor (<)
        //floor retorna o que é menor ou igual (<=)
        //higher retorna o primeiro maior (>)
        //ceiling retorna o que é maior ou igual (=>)

    }
}
