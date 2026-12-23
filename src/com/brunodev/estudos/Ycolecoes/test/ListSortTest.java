package com.brunodev.estudos.Ycolecoes.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSortTest {
    static void main(String[] args) {
        List<String> mangas = new ArrayList<>();
        mangas.add("Hellsing Ultimate");
        mangas.add("Pokemon");
        mangas.add("Berserk");
        mangas.add("Dragon ball Z");
        mangas.add("Attack on titan");

        Collections.sort(mangas); //Ordenando a lista em ordem alfabética (Se for uma lista de números será ordenada em ordem crescente).

        for (String n : mangas){
            System.out.println(n);
        }

        List<Double> dinheiros = new ArrayList<>();
        dinheiros.add(123.2);
        dinheiros.add(21.0);
        dinheiros.add(323.23);
        dinheiros.add(100.00);

        Collections.sort(dinheiros);

        System.out.println(dinheiros);
    }
}
