package org.example.cadastro.domain.documento;

import org.example.cadastro.domain.validation.ValidadorSimples;

public class RG extends Documento {

    public RG(String numero) {
        super(numero, new ValidadorSimples());
    }

    @Override
    public String getTipo() {
        return "RG";
    }
}