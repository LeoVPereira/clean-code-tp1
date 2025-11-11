package org.tp1.questao5;

public class InterfaceBancaria {
    private final ServicoBancario servico = new ServicoBancario();

    public void executar() {
        servico.criarConta("Ana", 1000);
        servico.criarConta("Bruno", 500);

        boolean sucesso = servico.transferir("Ana", "Bruno", 300);

        if (sucesso) {
            System.out.println("\n\nQUESTÂO 5 - Transferência realizada com sucesso!");
        } else {
            System.out.println("\n\nQUESTÂO 5 - Erro na transferência.");
        }

        System.out.println("--- Contas ---");
        servico.listarContas().forEach(System.out::println);
    }
}
