package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class MangaByIdComparator implements Comparator<Manga>{
    @Override
    public int compare(Manga manga1, Manga manga2) {
        return  manga1.getId().compareTo(manga2.getId());
    }
}

public class MangaSortTest {
    static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>();
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Bersek", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        //Ordenando essa lista com os objetos que nos criamos:
        Collections.sort(mangas);
        System.out.println("===");
        for (Manga manga : mangas) {
            System.out.println(manga);
        }


        Collections.sort(mangas, new MangaByIdComparator());
        //mangas.sort(new MangaByIdComparator()); podemos fazer dessa forma também. O sort não liga se tenhamos o comparable ou não, e sim se passamos um objeto que passa no teste É UM COMPARATOR.
        System.out.println("===");
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        //Diferença entre as ‘interfaces’ comparable e comparator quando falamos em ordenação:
        //Comparable: define a ordenação natural da própria classe. Ex.: Produto ordenado por preço.
        //Comparator: permite criar critérios alternativos de ordenação. Ex.: Produto por nome, marca, quantidade etc.
    }
}
