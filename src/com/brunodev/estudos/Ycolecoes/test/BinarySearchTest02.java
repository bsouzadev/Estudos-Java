package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySearchTest02 {
    static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>();
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Bersek", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        //Collections.sort(mangas);

        mangas.sort(new MangaByIdComparator());
        for (Manga m : mangas){
            System.out.println(m);
        }

        Manga mangaToSearch = new Manga(2L, "Dragon ball Z", 2.99);

        //System.out.println(Collections.binarySearch(mangas, mangaToSearch)); se estamos a usar a regra de ordenação pelo comparable fazemos assim.

        //Se estamos a usar a regra de ordenação pelo comparator fazemos assim:
        System.out.println(Collections.binarySearch(mangas, mangaToSearch, new MangaByIdComparator()));
    }
}