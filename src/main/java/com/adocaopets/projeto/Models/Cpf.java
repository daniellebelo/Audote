package com.adocaopets.projeto.Models;

/** Validação do CPF pelos dois dígitos verificadores. */
public final class Cpf {

    private Cpf() {
    }

    /** Recebe o CPF só com números. */
    public static boolean valido(String cpf) {
        // Sequências como 111.111.111-11 passam na conta, mas não são CPFs válidos
        if (!cpf.matches("[0-9]{11}") || cpf.matches("([0-9])\\1{10}")) {
            return false;
        }
        return digito(cpf, 9) == cpf.charAt(9) - '0' && digito(cpf, 10) == cpf.charAt(10) - '0';
    }

    /**
     * Multiplica os primeiros números por pesos decrescentes (o último peso é 2),
     * soma os resultados e usa o resto da divisão por 11.
     */
    private static int digito(String cpf, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += (cpf.charAt(i) - '0') * (quantidade + 1 - i);
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }
}
