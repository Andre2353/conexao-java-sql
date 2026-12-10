package com.adocao.model;

/**
 * Representa os tipos de animais disponíveis para cadastro de adoção.
 */
public enum TipoAnimal {
    CACHORRO("Cachorro"),
    GATO("Gato"),
    PAPAGAIO("Papagaio"),
    CHINCHILA("Chinchila");

    private final String descricao;

    TipoAnimal(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
