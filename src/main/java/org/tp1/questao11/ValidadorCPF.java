package org.tp1.questao11;

public class ValidadorCPF {
    public void validar(String cpf) throws ValidacaoException {
        if (cpf == null || cpf.isBlank()) {
            throw new ValidacaoException("CPF não pode ser nulo ou vazio.");
        }

        if (cpf.length() != 11) {
            throw new ValidacaoException("CPF deve conter exatamente 11 dígitos.");
        }

        if (!cpf.matches("\\d+")) {
            throw new ValidacaoException("CPF deve conter apenas números.");
        }
    }
}
