package com.brunodev.estudos.Ycolecoes.dominio;

import java.util.Objects;

public class Manga implements Comparable<Manga>{
    private Long Id;
    private String nome;
    private double preco;
    private int quantidade;

    public Manga(Long id, String nome, double preco) {
        Objects.requireNonNull(id, "Id não pode ser null");
        Objects.requireNonNull(nome, "Nome não pode ser null");
        Id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Manga(Long id, String nome, double preco, int quantidade) {
        this(id, nome, preco);
        this.quantidade = quantidade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Manga manga = (Manga) o;
        return Objects.equals(Id, manga.Id) && Objects.equals(nome, manga.nome) && Objects.equals(preco, manga.preco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Id, nome, preco);
    }

    @Override
    public int compareTo(Manga manga) { //Aqui estamos ordenando e comparando com base no ID.
        //Regra que devemos seguir:
        //Devemos retornar negativo se o this for menor que manga
        //if(this.Id < manga.getId()){
        //    return -1;
        //} else if (this.Id > manga.Id) { //Devemos retornar positivo se this for maior que manga
        //    return 1;
        //} else {
        //    return 0; //Devemos retornar 0 se this for igual a manga
        //}

        //Como o nosso critério de ordenação (id) é um Wrapper eles tem metodos que podemos utilizar, com isso o Long já implementou o compareTo e é um Comparable. Podemos reduzir o codigo acima para:
        return this.nome.compareTo(manga.getNome());

        //Se estivessemos trabalhando com tipos primitivos não iriamos poder fazer isso, pois tipos primitivos não tem metodos.
        //Se quisessemos ordenar com base no preço precisariamos fazer da seguinte maneira:
        //return Double.valueOf(preco).compareTo(manga.getPreco());
    }

    //ValueOf: já entrega um objeto pronto com aquele valor dentro.
    //Se já tem um int (10): nem precisa digitar Integer.valueOf(10) porque o Java faz isso sozinho ao escrever Integer x = 10;.
    //Se tem uma String ("10"): o Java não converte texto sozinho na atribuição, então você chama Integer x = Integer.valueOf("10"); para ele fabricar o objeto Integer a partir do texto.

    //Parse: serve para ler uma String e extrair dela um valor primitivo puro (int, double, boolean, etc.) — sem criar nenhum objeto.

    //
    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Manga{" +
                "Id=" + Id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidade=" + quantidade +
                '}';
    }
}



//1. Tipos Primitivos (int, double, boolean, char)
//Não possuem o metodo equals() porque não são objetos.
//Para comparar tipos primitivos, o Java usa direto o operador ==, que compara o valor puro guardado neles (ex: 10 == 10 é true).
//Nota sobre listas: Um ArrayList não aceita tipos primitivos diretamente; ele converte automaticamente para as classes Wrapper (Integer, Double, etc.), que são objetos.

//2. Objetos nativos do Java (String, Integer, Double, etc.)
//Como são objetos, eles têm o metodo equals().
//Você NÃO precisa sobrescrever nada, porque os criadores do Java já sobrescreveram o equals() dessas classes para comparar o valor/conteúdo (o texto da String, o número dentro do Integer), e não o endereço de memória.

// 3. Seus próprios objetos (Smartphone, Produto, Pessoa, etc.)
//Você PRECISA sobrescrever o equals() se quiser comparar pelo conteúdo dos atributos (como o número de serial).
//Se você não sobrescrever, a sua classe herda o equals() padrão da classe Object, que compara apenas o endereço de memória (como se fosse ==).

