package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Consumidor;
import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapTest03 {
    static void main(String[] args) {
        //Iremos fazer um map onde cada consumidor consumiu vários mangás

        Consumidor consumidor1 = new Consumidor("André");
        Consumidor consumidor2 = new Consumidor("Santo André");

        Manga manga = new Manga(5L, "Hellsing Ultimate", 19.9);
        Manga manga1 = new Manga(1L, "Bersek", 9.5);
        Manga manga2 = new Manga(4L, "Pokemon", 3.2);
        Manga manga3 = new Manga(3L, "Attack on titan", 11.20);
        Manga manga4 = new Manga(2L, "Dragon ball Z", 2.99);

        List<Manga> mangaConsumidor1List = List.of(manga, manga1, manga3);
        List<Manga> mangaConsumidor2List = List.of(manga2, manga4);

        Map<Consumidor, List<Manga>> consumidorMangaMap = new HashMap<>();
        consumidorMangaMap.put(consumidor1, mangaConsumidor1List);
        consumidorMangaMap.put(consumidor2, mangaConsumidor2List);

        for (Consumidor c : consumidorMangaMap.keySet()){
            System.out.println(c.getNome()+ ": ");
            //consumidorMangaMap.get() é uma lista, então iremos fazer outro array.
            for (Manga m: consumidorMangaMap.get(c)){
                System.out.println(m.getNome());
            }
        }
    }
}
