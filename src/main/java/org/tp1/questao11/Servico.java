package org.tp1.questao11;

public class Servico {
    private ValidadorCPF validador = new ValidadorCPF();

    public void processar(String dado) {
        try {
            validador.validar(dado);
            System.out.println("Processando: " + dado.toUpperCase());
        } catch (ValidacaoException e) {
            System.err.println("Falha ao processar dado: " + e.getMessage());
        }
    }
}
