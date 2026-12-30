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

class MangaPrecoComparator implements Comparator<Manga>{
    @Override
    public int compare(Manga o1, Manga o2) {
        return Double.compare(o1.getPreco(), o2.getPreco());
    }
}

public class NavigableSetTest {
    static void main(String[] args) {
        //NavigableSet adiciona alguns metodos que podemos usar para: buscar elementos vizinhos, fatiar intervalos com controle inclusivo/exclusivo e remover extremos. Não é possível inserir um elemento duplicado (é um set).

        //NavigableSet <Smartphone> set = new TreeSet<>(); classes com o nome tree geralmente precisam que as classes que estamos adicionando dentro dessa coleção tree tenham Comparable implementado. Ele não utiliza o equals para ver se os elementos são iguais, e sim o comparable.

        NavigableSet <Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator()); //Temos essa segunda opção quando a nossa classe não implementa comparable. Então podemos passar um comparator no construtor.

        Smartphone nokia = new Smartphone("123", "Nokia");
        set.add(nokia);


        NavigableSet<Manga> mangas = new TreeSet<>(new MangaPrecoComparator()); //TreeSet vai fazer a organização da nossa coleção baseado no compareTo, ou seja, os elementos já vão estar aqui dentro ordenados.
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Bersek", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        //alguns metodos que podemos usar:
        //mangas.descendingSet(); deixa a lista ordenada de trás para frente.

        //metodos para comparação baseado no objeto que passamos (Compara de acordo com o comparable ou comparator).
        //lower retorna o que é menor (<)
        //floor retorna o que é menor ou igual (<=)
        //higher retorna o primeiro maior (>)
        //ceiling retorna o que é maior ou igual (=>)

        Manga yuHa = new Manga(21L, "Yuyu Hakusho", 3.2, 5);
        System.out.println("===");
        System.out.println(mangas.lower(yuHa));
        System.out.println(mangas.floor(yuHa));
        System.out.println(mangas.higher(yuHa));
        System.out.println(mangas.ceiling(yuHa));

        //metodos para remoção de elementos da lista:
        //pollFirst retorna/tira o primeiro elemento da lista.
        //pollLast retorna/tira o último elemento da lista.

    }
}
