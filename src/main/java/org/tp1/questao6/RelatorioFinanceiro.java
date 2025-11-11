package org.tp1.questao6;
import java.util.List;
public class RelatorioFinanceiro {
    public void gerarRelatorio(List<String> clientes, List<Double> saldos) {
        imprimirCabecalho();
        imprimirLinhas(clientes, saldos);
        imprimirRodape();
    }

    private void imprimirCabecalho() {
        System.out.println("\n\n=== QUESTÃO 6 - Relatório Financeiro ===");
    }

    private void imprimirLinhas(List<String> clientes, List<Double> saldos) {
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(formatarLinha(clientes.get(i), saldos.get(i)));
        }
    }

    private String formatarLinha(String cliente, double saldo) {
        return String.format("Cliente: %s - Saldo: R$ %.2f", cliente, saldo);
    }

    private void imprimirRodape() {
        System.out.println("===========================");
        System.out.println("Fim do Relatório");
    }
}
