package org.example.cadastro.domain;

public class Filiacao {

    private String nomePai;
    private String nomeMae;

    public Filiacao(String nomeMae, String nomePai) {
        this.nomeMae = nomeMae;
        this.nomePai = nomePai;
    }

    @Override
    public String toString() {
        return String.format("Mãe: %s, Pai: %s", nomeMae, nomePai);
    }

    public String getNomePai() {
        return nomePai;
    }

    public void setNomePai(String nomePai) {
        this.nomePai = nomePai;
    }

    public String getNomeMae() {
        return nomeMae;
    }

    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }
}