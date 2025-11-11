package org.tp1.questao12;

public class MetodoPagamentoInvalidoException extends Exception {
    public MetodoPagamentoInvalidoException(String metodo) {
        super("Método de pagamento inválido: " + metodo);
    }
}
