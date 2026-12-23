package com.brunodev.estudos.Ycolecoes.dominio;

public class Smartphone {
    private String serialNumber;
    private String marca;

    public Smartphone(String serialNumber, String marca){
        this.serialNumber = serialNumber;
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    //Sobre escrevendo o equals de ‘Smartphone’ para ele não comparar mais a referência das variáveis, e sim um conteúdo (atributo) especifico.
    //Getter + equals(): compara atributos específicos do objeto.
    //Equals() sobrescrito: define o critério de igualdade dos próprios objetos para sabermos se eles são iguais.
    //A finalidade de sobrescrever o equals(): é permitir que a sua classe defina o que significa dois objetos serem iguais.

    //Tem algumas regras para fazer isso:
    //Reflexivo: x.equals(x) tem que ser true para tudo que for diferente de null
    //Simétrico: para x e y diferentes de null, se x.equals(y) == true logo, y.equals(x) == true
    //Transitividade: para x,y,z diferentes de null, se x.equals(y) == true, e x.equals(z) == true logo, y.equals(z) == true.
    //Consistente: x.equals(x) sempre retorna true se x for diferente de null.
    //Para x diferente de null, x.equals(null) tem que retornar false.
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;

        //this é o objeto que chamou o método.
        if(this == obj) return true; //compara se as duas variáveis apontam para o mesmo end de memória.

        if(this.getClass() != obj.getClass()) return false; //verifica se os objetos são de classes diferentes.

        //O nosso critério de comparação está sendo o número do serial.
        Smartphone smartphone = (Smartphone) obj;
        return this.serialNumber != null && this.serialNumber.equals(smartphone.serialNumber);//Esse equals é o da string, pois serialNumber é uma! Então comparamos se o número do serial é igual.

    }

    //Critério para sobrescrever hashCode:
    //se x.equals(y) == true, então y.hashCode() tem que ser == x.hashCode() (retornar o mesmo numero).
    //y.hashCode() == x.hashCode() não necessariamente o equals de y.equals(x) tem que ser true
    //x.equals(y) == false, hashCode tem que ser diferente.
    //y.hashCode() != x.hashCode() então x.equals(y) deverá ser falso.

    @Override
    public int hashCode() { //Retorna um número (int) associado ao objeto.
        return serialNumber == null ? 0 : this.serialNumber.hashCode(); //como no equals o criterio foi o serial, aqui também deve ser.
    }


    // hashCode() retorna um número inteiro associado ao objeto.
    // É utilizado para auxiliar na organização e localização de objetos
    // em estruturas como HashSet e HashMap.

    // REGRA:
    // Se dois objetos são iguais pelo equals(), obrigatoriamente
    // precisam possuir o mesmo hashCode().

    // O contrário não é obrigatório:
    // dois objetos podem ter o mesmo hashCode() e serem diferentes
    // pelo equals() (colisão de hash).

    // Ao sobrescrever equals(), também devemos sobrescrever hashCode(),
    // utilizando os mesmos atributos como critério de igualdade.


    @Override
    public String toString() {
        return "Smartphone{" +
                "serialNumber='" + serialNumber + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }
}
