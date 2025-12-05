package com.loja.livraria.cart;

import com.loja.livraria.models.Produto;


public class ItemCarrinho {
    private Produto produto;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int q) { this.quantidade = q; }

    public double calcularValor() {
        return produto.calcularValorFinal(quantidade);
    }

    @Override
    public String toString() {
        return String.format("%s x%d - R$ %.2f", produto.getNome(), quantidade, calcularValor());
    }
}
