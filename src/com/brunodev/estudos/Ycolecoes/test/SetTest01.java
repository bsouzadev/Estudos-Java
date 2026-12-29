package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.HashSet;
import java.util.Set;

public class SetTest01 { //O set não permite elementos duplicados dentro da coleção.
    static void main(String[] args) {
        Set<Manga> mangas = new HashSet<>(); //É uma coleção que permite apenas elementos únicos e esses elementos são organizados pelo Hash, ou seja, não tem como garantir como os elementos vão estar dentro da nossa lista, pois eles podem se reajustar baseado no que vamos inserir.
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Bersek", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        //Set não é indexado (não possui índice), precisamos navegar pela coleção e ele não mantem a ordem de inserção (se quisermos isso utilizando um hash utilizamos um linkedhashset).
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

    }
}
