package br.senai.home;

public class Cliente {

    private final String nome;
    private final String email;
    private final String numero;

    public Cliente(String nome, String email, String numero) {
        this.nome = nome;
        this.email = email;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getNumero() {
        return numero;
    }
}