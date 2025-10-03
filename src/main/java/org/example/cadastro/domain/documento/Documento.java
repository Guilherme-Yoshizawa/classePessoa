package org.example.cadastro.domain.documento;

import org.example.cadastro.domain.validation.ValidadorDocumento;

public abstract class Documento {

    protected final String numero;
    private final ValidadorDocumento estrategiaDeValidacao;

    public Documento(String numero, ValidadorDocumento estrategiaDeValidacao) {
        this.numero = numero;
        this.estrategiaDeValidacao = estrategiaDeValidacao;
    }

    public boolean validar() {
        return this.estrategiaDeValidacao.valida(this.numero);
    }

    public abstract String getTipo();

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return String.format("%s: %s", getTipo(), numero);
    }
}