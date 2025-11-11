package org.tp1.questao10;

public class Servico {
    public void processar(String dado) {
        if (dado == null) {
            System.err.println("Erro: dado não pode ser nulo.");
            return;
        }

        System.out.println("Processando: " + dado.toUpperCase());
    }
}
