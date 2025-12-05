package com.loja.livraria.models;

/**
 * Livro concreto (Produto) - aqui usamos herança para representar livros físicos e digitais
 */
public class Livro extends Produto {
    private boolean digital;
    private double pesoKg; // relevante para frete quando não digital

    public Livro(String id, String nome, String categoria, String descricao, double preco, int estoque, boolean digital, double pesoKg) {
        super(id, nome, categoria, descricao, preco, estoque);
        this.digital = digital;
        this.pesoKg = pesoKg;
    }

    public boolean isDigital() { return digital; }
    public double getPesoKg() { return pesoKg; }

    @Override
    public double calcularValorFinal(int quantidade) {
        double subtotal = getPreco() * quantidade;
        if (digital) {
            // taxa de plataforma de 2% para digitais
            return subtotal + subtotal * 0.02;
        } else {
            // frete simplificado: R$5 por kg total
            double frete = 5.0 * (pesoKg * quantidade);
            return subtotal + frete;
        }
    }
}
