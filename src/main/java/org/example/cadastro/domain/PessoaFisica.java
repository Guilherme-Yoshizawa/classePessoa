package org.example.cadastro.domain;

import org.example.cadastro.domain.documento.Documento;
import org.example.cadastro.domain.enums.TipoSanguineo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PessoaFisica extends Pessoa {

    private LocalDate dataNascimento;
    private Optional<TipoSanguineo> tipoSanguineo;
    private Filiacao filiacao;
    private final List<Documento> documentos;

    public PessoaFisica(String nome, LocalDate dataNascimento, Filiacao filiacao) {
        super(nome);
        this.dataNascimento = dataNascimento;
        this.filiacao = filiacao;
        this.documentos = new ArrayList<>();
        this.tipoSanguineo = Optional.empty();
    }

    @Override
    public void apresentar() {
        System.out.println("=============================================");
        System.out.println("            FICHA DE PESSOA FÍSICA           ");
        System.out.println("=============================================");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("Data de Nascimento: " + getDataNascimento());
        System.out.println("Filiação: " + getFiliacao());

        String tipoSanguineoStr = tipoSanguineo
                .map(TipoSanguineo::toString)
                .orElse("Não informado");
        System.out.println("Tipo Sanguíneo: " + tipoSanguineoStr);

        System.out.println("\n- Documentos -");
        for (Documento doc : this.documentos) {
            System.out.printf("%s (Válido: %s)\n", doc, doc.validar());
        }

        System.out.println("\n- Contatos -");
        getContatos().forEach(System.out::println);

        System.out.println("\n- Endereços -");
        getEnderecos().forEach(System.out::println);
        System.out.println("=============================================\n");
    }

    public void adicionarDocumento(Documento documento) {
        if (documento != null) {
            this.documentos.add(documento);
        }
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Optional<TipoSanguineo> getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(TipoSanguineo tipoSanguineo) {
        this.tipoSanguineo = Optional.ofNullable(tipoSanguineo);
    }

    public Filiacao getFiliacao() {
        return filiacao;
    }

    public void setFiliacao(Filiacao filiacao) {
        this.filiacao = filiacao;
    }

    public List<Documento> getDocumentos() {
        return new ArrayList<>(this.documentos);
    }
}