package org.example.cadastro.domain.enums;

public enum TipoContato {

    TELEFONE_CELULAR("Telefone Celular"),
    TELEFONE_FIXO("Telefone Fixo"),
    EMAIL("E-mail");

    private final String descricao;

    TipoContato(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}