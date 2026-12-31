package com.brunodev.estudos.Ycolecoes.test;

import java.util.HashMap;
import java.util.Map;

public class MapTest {
    static void main(String[] args) {
        //Map trabalha com chave e valor (para cada chave temos um valor), cada chave representa um elemento unico.
        //LinkedHashMap serve para manter a ordem de inserção.
        Map<String, String> map = new HashMap<>(); //Tem hash, então não tem uma ordem específica. Ordena as chaves baseado no hash. Precisamos do equals e hashCode implementados, e não pode chaves duplicadas.
        map.put("teklado", "teclado");
        map.put("mouza", "mouse");
        map.put("vc", "você");
        //map.put("vc", "você2"); nesse caso irá sobrescrever a entrada de cima.
        //map.putIfAbsent("vc", "voce2"); esse metodo só irá adicionar caso não exista a chave.

        //Podemos navegar sobre o nosso map de duas formas: via chave ou valor.
        //Navegando o map através das chaves:
        for (String key : map.keySet()){ //Retorna um set de String, pois cada chave (key) é unica.
            System.out.println(key + ": " + map.get(key)); //Podemos pegar o valor, pois toda a chave está associada a um valor.
        }

        System.out.println("===");

        //Navegando o map através dos valores:
        for (String valor : map.values()){
            System.out.println(valor); //Aqui retornamos somente os valores das nossas chaves.
        }

        System.out.println("===");

        //Podemos imprimir as chaves e os valores associadas a elas dessa segunda forma:
        for (Map.Entry<String, String> entry : map.entrySet()){
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

    }
}
