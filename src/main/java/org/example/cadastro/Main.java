package org.example.cadastro;

import org.example.cadastro.domain.Contato;
import org.example.cadastro.domain.Endereco;
import org.example.cadastro.domain.Filiacao;
import org.example.cadastro.domain.PessoaFisica;
import org.example.cadastro.domain.documento.CPF;
import org.example.cadastro.domain.documento.Documento;
import org.example.cadastro.domain.documento.RG;
import org.example.cadastro.domain.enums.TipoContato;
import org.example.cadastro.domain.enums.TipoSanguineo;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Filiacao filiacaoJoao = new Filiacao("Maria da Silva", "José da Silva");
        Endereco resJoao = new Endereco("Rua das Flores", "123", "Apto 101", "Centro", "São Paulo", "SP", "01000-000");
        Contato emailJoao = new Contato(TipoContato.EMAIL, "joao.silva@email.com");
        Contato celJoao = new Contato(TipoContato.TELEFONE_CELULAR, "(11) 99999-8888");

        PessoaFisica joao = new PessoaFisica("João da Silva", LocalDate.of(1990, 5, 15), filiacaoJoao);

        joao.setTipoSanguineo(TipoSanguineo.O_POSITIVO);
        joao.adicionarEndereco(resJoao);
        joao.adicionarContato(emailJoao);
        joao.adicionarContato(celJoao);

        Documento cpfJoao = new CPF("12345678901");
        Documento rgJoao = new RG("9876543-2");
        joao.adicionarDocumento(cpfJoao);
        joao.adicionarDocumento(rgJoao);

        joao.apresentar();

        PessoaFisica ana = new PessoaFisica("Ana Souza", LocalDate.of(1985, 1, 20), new Filiacao("Laura Souza", "Marcos Souza"));
        Endereco resAna = new Endereco("Rua dos Tijolos", "999", "Apto 202", "Jardim das Rosas", "São Paulo", "SP", "01111-111");
        Contato emailAna = new Contato(TipoContato.TELEFONE_FIXO, "1147447745");
        ana.adicionarDocumento(new CPF("11122233344"));

        ana.setTipoSanguineo(TipoSanguineo.A_NEGATIVO);
        ana.adicionarEndereco(resAna);
        ana.adicionarContato(emailAna);

        ana.apresentar();
    }
}