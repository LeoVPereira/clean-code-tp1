package org.tp1;

import org.tp1.questao12.MetodoPagamentoInvalidoException;
import org.tp1.questao12.Pagamento;
import org.tp1.questao3.CarrinhoDeCompras;
import org.tp1.questao3.RelatorioCarrinho;
import org.tp1.questao4.Biblioteca;
import org.tp1.questao5.InterfaceBancaria;
import org.tp1.questao6.RelatorioFinanceiro;
import org.tp1.questao7.ContaBancaria;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //QUESTÃ 3
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarItem("Arroz", 5.50, 2);
        carrinho.adicionarItem("Feijão", 8.00, 1);

        RelatorioCarrinho relatorio = new RelatorioCarrinho();
        String resultado = relatorio.gerar(carrinho);

        System.out.println(resultado);

        //QUESTÃO 4
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarLivro("Dom Casmurro");
        biblioteca.adicionarLivro("O Cortiço");
        if (biblioteca.emprestarLivro("Dom Casmurro")) {
            System.out.println("\n\n QUESTÃO  4 - Livro emprestado com sucesso!");
        } else {
            System.out.println("\n\n QUESTÃO  4 - Livro não disponível.");
        }

        biblioteca.devolverLivro("Dom Casmurro");

        biblioteca.listarLivros().forEach(System.out::println);

        //QUESTÂO 5
        new InterfaceBancaria().executar();

        //QUESTÃO 6
        RelatorioFinanceiro relatorio1 = new RelatorioFinanceiro();

        relatorio1.gerarRelatorio(
                Arrays.asList("Ana", "Bruno", "Carla"),
                Arrays.asList(1500.0, 2300.5, 980.75)
        );

        //QUESTÃO 7
        ContaBancaria conta = new ContaBancaria("Alice", 1000);

        conta.depositar(200);
        System.out.println("\n\n QUESTÃO  7 - Saldo após depósito: " + conta.getSaldo());

        conta.sacar(500);
        System.out.println("Saldo após saque: " + conta.getSaldo());

        // conta.depositar(-50);  // -> Lança exceção
        // conta.sacar(2000);     // -> Lança exceção

        //QUESTÃO 12
        Pagamento pagamento = new Pagamento();

        try {
            pagamento.processarPagamento(150.0, "cartao");
            pagamento.processarPagamento(200.0, "pix"); // Inválido
        } catch (MetodoPagamentoInvalidoException e) {
            System.err.println("\n\n QUESTÃO  12 - Falha ao processar pagamento: " + e.getMessage());
        }

        System.out.println("\n\n QUESTÃO  12 - Fluxo do programa continua normalmente.");
    }
}