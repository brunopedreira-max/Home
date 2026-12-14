package br.senai.home;

public class ClienteInvalidoException extends Exception {
    public ClienteInvalidoException(String mensagem) {
        super(mensagem);
    }
}