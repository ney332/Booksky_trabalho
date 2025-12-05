package com.loja.livraria.models;

/**
 * Classe abstrata Produto - parte OO do projeto
 */
public abstract class Produto {
    private String id;
    private String nome;
    private String categoria;
    private String descricao;
    private double preco;
    private int estoque;

    public Produto(String id, String nome, String categoria, String descricao, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void setPreco(double preco) { this.preco = preco; }
    public void debitarEstoque(int qtd) { this.estoque = Math.max(0, this.estoque - qtd); }

    // Método polimórfico: subclasses podem alterar cálculo final (ex.: frete, taxas)
    public abstract double calcularValorFinal(int quantidade);

    @Override
    public String toString() {
        return String.format("%s [%s] - R$ %.2f - %s (estoque: %d)", nome, categoria, preco, descricao, estoque);
    }
}
