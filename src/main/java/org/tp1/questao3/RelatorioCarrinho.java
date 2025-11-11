package org.tp1.questao3;

public class RelatorioCarrinho {
    public String gerar(CarrinhoDeCompras carrinho) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Carrinho de Compras - QUESTÃO 3 ===\n");
        for (Item item : carrinho.getItens()) {
            sb.append(String.format("%s - R$ %.2f x %d = R$ %.2f\n",
                    item.getNome(), item.getPreco(),
                    item.getQuantidade(), item.getSubtotal()));
        }
        sb.append(String.format("Total: R$ %.2f", carrinho.calcularTotal()));
        return sb.toString();
    }
}
