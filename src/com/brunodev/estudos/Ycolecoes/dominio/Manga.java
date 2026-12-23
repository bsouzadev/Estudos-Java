package com.brunodev.estudos.Ycolecoes.dominio;

import java.util.Objects;

public class Manga {
    private Long Id;
    private String nome;
    private Double preco;

    public Manga(Long id, String nome, Double preco) {
        Id = id;
        this.nome = nome;
        this.preco = preco;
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

    @Override
    public String toString() {
        return "Manga{" +
                "Id=" + Id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                '}';
    }
}
