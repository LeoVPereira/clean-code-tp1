package org.tp1.questao12;

public class Pagamento {
    public void processarPagamento(double valor, String metodo) throws MetodoPagamentoInvalidoException {
        if (metodo == null || metodo.isBlank()) {
            throw new MetodoPagamentoInvalidoException("vazio ou nulo");
        }

        switch (metodo.toLowerCase()) {
            case "cartao" -> System.out.println("Pagamento de R$" + valor + " realizado via cartão.");
            case "boleto" -> System.out.println("Pagamento de R$" + valor + " realizado via boleto.");
            default -> throw new MetodoPagamentoInvalidoException(metodo);
        }
    }
}
