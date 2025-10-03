package org.example.cadastro.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Pessoa {

    private final UUID id;
    private String nome;
    private final List<Endereco> enderecos;
    private final List<Contato> contatos;

    public Pessoa(String nome) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.enderecos = new ArrayList<>();
        this.contatos = new ArrayList<>();
    }

    public abstract void apresentar();

    public void adicionarEndereco(Endereco endereco) {
        if (endereco != null) {
            this.enderecos.add(endereco);
        }
    }

    public void adicionarContato(Contato contato) {
        if (contato != null) {
            this.contatos.add(contato);
        }
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Endereco> getEnderecos() {
        return new ArrayList<>(this.enderecos);
    }

    public List<Contato> getContatos() {
        return new ArrayList<>(this.contatos);
    }
}