package org.example.cadastro.domain.validation;

public class ValidadorCPF implements ValidadorDocumento {

    @Override
    public boolean valida(String numero) {
        System.out.println("Executando estratégia de validação para CPF: " + numero);
        return numero != null && numero.matches("\\d{11}");
    }
}