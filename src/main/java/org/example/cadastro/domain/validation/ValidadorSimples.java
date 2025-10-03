package org.example.cadastro.domain.validation;

public class ValidadorSimples implements ValidadorDocumento {

    @Override
    public boolean valida(String numero) {
        System.out.println("Executando estratégia de validação simples para: " + numero);
        return numero != null && !numero.trim().isEmpty();
    }
}