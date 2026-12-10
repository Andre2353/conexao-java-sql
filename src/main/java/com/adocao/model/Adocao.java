package com.adocao.model;

import java.util.Objects;

/**
 * Entidade que representa um registro de adoção de animal.
 */
public class Adocao {

    private Integer id;
    private String nome;
    private int idade;
    private TipoAnimal tipo;
    private String raca;
    private String endereco;
    private String telefone;

    public Adocao() {
    }

    public Adocao(String nome, int idade, TipoAnimal tipo, String raca, String endereco, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.raca = raca;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public Adocao(Integer id, String nome, int idade, TipoAnimal tipo, String raca, String endereco, String telefone) {
        this(nome, idade, tipo, raca, endereco, telefone);
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public TipoAnimal getTipo() {
        return tipo;
    }

    public void setTipo(TipoAnimal tipo) {
        this.tipo = tipo;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Adocao adocao)) return false;
        return Objects.equals(id, adocao.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Adocao{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", tipo=" + tipo +
                ", raca='" + raca + '\'' +
                ", endereco='" + endereco + '\'' +
                ", telefone='" + telefone + '\'' +
                '}';
    }
}
