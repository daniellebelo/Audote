package com.adocaopets.projeto.Models;

/** Regras de e-mail e telefone usadas no cadastro de conta e de pet. */
public final class Contato {

    private Contato() {
    }

    public static void validar(String email, String telefone) {
        if (email == null || !email.trim().matches("[^@ ]+@[^@ ]+")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        int digitos = numeros(telefone).length();
        if (digitos < 10 || digitos > 13) {
            throw new IllegalArgumentException("Informe o WhatsApp ou telefone com DDD.");
        }
    }

    public static String numeros(String texto) {
        return texto == null ? "" : texto.replaceAll("[^0-9]", "");
    }
}
