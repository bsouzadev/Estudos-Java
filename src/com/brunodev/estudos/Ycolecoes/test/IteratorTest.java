package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTest { //Removendo algo de um ArrayList.
    static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>();
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Manga(1L, "Bersek", 9.5, 5));
        mangas.add(new Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Manga(3L, "Attack on titan", 11.20, 2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));

        //Iterator é uma classe que checa antes de fazer alguma ação.
        Iterator<Manga> mangaIterator = mangas.iterator();
        while (mangaIterator.hasNext()){ //Enquanto existir mangas...
            Manga mangaNext = mangaIterator.next();//Pegue ele
            if (mangaNext.getQuantidade() == 0){
                mangaIterator.remove();
            }
        }

        System.out.println(mangas);

        //Podemos fazer dessa forma mais simples:
        //Sintaxe: Variável de referência -> lógica de negócio
        mangas.removeIf(manga -> manga.getQuantidade() == 0);
        //Ou seja, navegue por todos os mangas e remove se você achar um manga com getQuantidade = 0;
        System.out.println(mangas);
    }
}
