package org.example.cadastro.domain;

import org.example.cadastro.domain.enums.TipoContato;

public class Contato {

    private TipoContato tipo;
    private String valor;

    public Contato(TipoContato tipo, String valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return String.format("%s: %s", tipo.getDescricao(), valor);
    }

    public TipoContato getTipo() {
        return tipo;
    }

    public void setTipo(TipoContato tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}