package com.adocaopets.projeto.Models;

/** Regras de e-mail e telefone usadas no cadastro de conta e de pet. */
public final class Contato {

    private Contato() {
    }

    public static void validar(String email, String telefone) {
        if (email == null || !email.trim().matches("[^@ ]+@[^@ ]+")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        if (!telefoneValido(telefone)) {
            throw new IllegalArgumentException(
                    "Informe um telefone válido com DDD, como (13) 99999-0000.");
        }
    }

    /**
     * DDD com dois números (sem zero), seguido de celular (9 dígitos, começando com 9)
     * ou fixo (8 dígitos, começando de 2 a 5). O código do país (55) é opcional.
     */
    public static boolean telefoneValido(String telefone) {
        if (telefone == null || !telefone.matches("[0-9 ()+.-]+")) {
            return false;
        }
        String digitos = numeros(telefone);
        if (digitos.length() > 11 && digitos.startsWith("55")) {
            digitos = digitos.substring(2);
        }
        return digitos.matches("[1-9]{2}(9[0-9]{8}|[2-5][0-9]{7})");
    }

    public static String numeros(String texto) {
        return texto == null ? "" : texto.replaceAll("[^0-9]", "");
    }
}
