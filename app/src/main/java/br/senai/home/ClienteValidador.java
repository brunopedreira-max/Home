package br.senai.home;

public class ClienteValidador {

    public static void validar(String nome, String email, String numero)
            throws ClienteInvalidoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ClienteInvalidoException("Digite um nome");
        }
        if (email != null && !email.isEmpty() && !email.contains("@")) {
            throw new ClienteInvalidoException("E-mail inválido");
        }
    }
}