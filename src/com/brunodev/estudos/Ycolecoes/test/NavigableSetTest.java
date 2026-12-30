package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Manga;
import com.brunodev.estudos.Ycolecoes.dominio.Smartphone;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.TreeSet;

class SmartphoneMarcaComparator implements Comparator<Smartphone>{

    @Override
    public int compare(Smartphone o1, Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

public class NavigableSetTest {
    static void main(String[] args) {
        //NavigableSet adiciona alguns metodos que podemos usar para: buscar elementos vizinhos, fatiar intervalos com controle inclusivo/exclusivo e remover extremos. Não é possível inserir um elemento duplicado (é um set).

        //NavigableSet <Smartphone> set = new TreeSet<>(); classes com o nome tree geralmente precisam que as classes que estamos adicionando dentro dessa coleção tree tenham Comparable implementado.

        NavigableSet <Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator()); //Temos essa segunda opção quando a nossa classe não implementa comparable. Então podemos passar um comparator no construtor.

        Smartphone nokia = new Smartphone("123", "Nokia");
        set.add(nokia);


        NavigableSet<Manga> mangas = new TreeSet<>(); //TreeSet vai fazer a organização da nossa coleção baseado no compareTo, ou seja, os elementos já vão estar aqui dentro ordenados.
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Bersek", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        for (Manga manga : mangas) {
            System.out.println(manga);
        }

    }
}
