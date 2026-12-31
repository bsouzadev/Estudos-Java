package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Consumidor;
import com.brunodev.estudos.Ycolecoes.dominio.Manga;

import java.util.HashMap;
import java.util.Map;

public class MapTest02 {
    static void main(String[] args) {
        //Iremos fazer um map onde cada consumidor consumiu um mangá

        Consumidor consumidor1 = new Consumidor("André");
        Consumidor consumidor2 = new Consumidor("Santo André");

        Manga manga = new Manga(5L, "Hellsing Ultimate", 19.9);
        Manga manga1 = new Manga(1L, "Bersek", 9.5);
        Manga manga2 = new Manga(4L, "Pokemon", 3.2);
        Manga manga3 = new Manga(3L, "Attack on titan", 11.20);
        Manga manga4 = new Manga(2L, "Dragon ball Z", 2.99);

        Map<Consumidor, Manga> consumidorMangaMap = new HashMap<>();
        consumidorMangaMap.put(consumidor1, manga);
        consumidorMangaMap.put(consumidor2, manga3);

        for (Consumidor c : consumidorMangaMap.keySet()){
            System.out.println(c.getNome() + ": " + consumidorMangaMap.get(c).getNome());
        }
    }
}
