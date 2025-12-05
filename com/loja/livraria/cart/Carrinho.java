package com.loja.livraria.cart;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Carrinho {
    private final List<ItemCarrinho> itens = new ArrayList<>();

    public List<ItemCarrinho> getItens() { return new ArrayList<>(itens); }

    public void adicionarProduto(com.loja.livraria.models.Produto produto, int quantidade) {
        Optional<ItemCarrinho> existente = itens.stream()
            .filter(i -> i.getProduto().getId().equals(produto.getId()))
            .findFirst();
        if (existente.isPresent()) {
            existente.get().setQuantidade(existente.get().getQuantidade() + quantidade);
        } else {
            itens.add(new ItemCarrinho(produto, quantidade));
        }
/*filter verifica se os itens da lista sao bool */

        if (produto instanceof com.loja.livraria.models.Livro) {
            com.loja.livraria.models.Livro l = (com.loja.livraria.models.Livro) produto;
            if (!l.isDigital()) {
                l.debitarEstoque(quantidade);
            }
        }
    }

    public void removerProdutoPorId(String produtoId) {
        itens.removeIf(i -> i.getProduto().getId().equals(produtoId));
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemCarrinho::calcularValor).reduce(0.0, Double::sum);
    }

//    public int contarItens() {
//        return itens.stream().mapToInt(ItemCarrinho::getQuantidade).sum();
//    }

    public void limpar() {
        itens.clear();
    }
}
