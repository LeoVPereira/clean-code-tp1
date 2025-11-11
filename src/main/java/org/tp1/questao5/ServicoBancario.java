package org.tp1.questao5;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class ServicoBancario {
    private final List<Conta> contas = new ArrayList<>();

    public Conta criarConta(String titular, double saldoInicial) {
        Conta conta = new Conta(titular, saldoInicial);
        contas.add(conta);
        return conta;
    }

    public boolean transferir(String origem, String destino, double valor) {
        Optional<Conta> contaOrigem = buscarConta(origem);
        Optional<Conta> contaDestino = buscarConta(destino);

        if (contaOrigem.isPresent() && contaDestino.isPresent()) {
            if (contaOrigem.get().sacar(valor)) {
                contaDestino.get().depositar(valor);
                return true;
            }
        }
        return false;
    }

    public Optional<Conta> buscarConta(String titular) {
        return contas.stream()
                .filter(c -> c.getTitular().equalsIgnoreCase(titular))
                .findFirst();
    }

    public List<Conta> listarContas() {
        return new ArrayList<>(contas);
    }

}
