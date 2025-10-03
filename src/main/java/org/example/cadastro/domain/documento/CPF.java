package org.example.cadastro.domain.documento;

import org.example.cadastro.domain.validation.ValidadorCPF;

public class CPF extends Documento {

    public CPF(String numero) {
        super(numero, new ValidadorCPF());
    }

    @Override
    public String getTipo() {
        return "CPF";
    }
}