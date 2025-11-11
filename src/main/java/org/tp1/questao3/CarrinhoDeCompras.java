package org.tp1.questao3;
import java.util.ArrayList;
import java.util.List;
public class CarrinhoDeCompras {
    private final List<Item> itens;

    public CarrinhoDeCompras() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(String nome, double preco, int quantidade) {
        itens.add(new Item(nome, preco, quantidade));
    }

    public double calcularTotal() {
        double total = 0;
        for (Item item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public List<Item> getItens() {
        return new ArrayList<>(itens); // retorna cópia para evitar vazamento de implementação
    }
}
