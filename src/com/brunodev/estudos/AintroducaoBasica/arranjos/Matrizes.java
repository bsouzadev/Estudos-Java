package com.brunodev.estudos.AintroducaoBasica.arranjos;

public class Matrizes {
    public static void main(String[] args) {
        // primeiro array representa os meses
        // o segundo representa os dias do mes.
        int dias[][] = new int[3][3];

        for (int i = 0; i < dias.length; i++) {
            for (int k = 0; k < dias[i].length; k++) {
                dias[i][k] = 10;
            }
        }

        //
        for (int i = 0; i < dias.length; i++) { //percorre as linhas
            for (int k = 0; k < dias[i].length; k++) { // pega o "tamanho de cada ref do vetor apontado". Percorre as colunas.
                System.out.println(dias[i][k]);
            }
            System.out.println();
        }

//        dias.length → quantidade de linhas.
//        dias[i].length → quantidade de elementos da linha atual. Acessa a linha e a quantidade de colunas que ela possui.

        //
        System.out.println("Utilizando foreach");
        for (int arrayBase[] : dias) {
            for (int num : arrayBase) {
                System.out.println(num);
            }
        }
    }
}
