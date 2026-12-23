package com.brunodev.estudos.Ycolecoes.test;

import com.brunodev.estudos.Ycolecoes.dominio.Smartphone;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneListTest {
    static void main() {
        Smartphone smartphone = new Smartphone("1ABC1", "iphone");
        Smartphone smartphone2 = new Smartphone("22222", "Pixel");
        Smartphone smartphone3 = new Smartphone("33334", "Samsung");

        List<Smartphone> smartphones = new ArrayList<>();
        smartphones.add(smartphone);
        smartphones.add(smartphone2);
        smartphones.add(0, smartphone3); //Fazendo smartphone3 ser adicionado numa posição específica.
        //smartphones.clear(); limpa tudo o que está dentro do array

        //System.out.println(smartphones);

        for (Smartphone s : smartphones){
            System.out.println(s);
        }

        //Método para saber se um objeto está contido em uma lista:
        Smartphone smartphone4 = new Smartphone("22222", "Pixel");
        System.out.println(smartphones.contains(smartphone4)); //As listas têm esse metodo que retorna true ou false para saber se aquele objeto existe dentro da lista.
        //


        //Método para ver o índice do objeto que estamos passando.
        int indexOfSmart = smartphones.indexOf(smartphone4); //Retorna o índice que o objeto está na lista, ou retorna -1 que significa que ele não está na lista.
        System.out.println(indexOfSmart);

        //Retornando um objeto contido no arrayList pelo seu índice.
        System.out.println(smartphones.get(indexOfSmart));

        //Tanto indexOf quanto contains usam o equals sobrescrito por debaixo dos panos para verificar se um objeto específico está presente no arrayList (Eles verificam com base no que especificamos no equals, podemos perceber que smartphone4 não está contido no arrayList, porém como no equals o nosso critério de objetos iguais é o número do serial, e o serial de smartphone4 é igual ao do smartphone2 o resultado voltou true). Boa prática sempre é sobrescrever o equals e o hashCode


        //Verificar a mesma instância na memória (==): Você precisa percorrer a lista manualmente (com for ou stream().anyMatch()) usando ==, pois o ArrayList não oferece um metodo pronto para ignorar o seu equals().
        //Verificar igualdade pelo seu critério (contains()): O metodo delega a comparação diretamente para o seu metodo equals(). Ele responde se existe algum objeto na lista que atenda à regra de negócio que você definiu (no seu caso, ter o mesmo número de serial).
        //(A única exceção é se você não sobrescrever o equals() na sua classe. Nesse caso específico, o equals() herdado de Object usa == por baixo dos panos, fazendo o contains() buscar pela mesma instância na memória).

    }
}
