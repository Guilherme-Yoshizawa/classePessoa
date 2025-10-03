package org.example.cadastro.domain.validation;

@FunctionalInterface
public interface ValidadorDocumento {
    boolean valida(String numero);
}