package com.loja.livraria.catalog;

import com.loja.livraria.models.Livro;
import com.loja.livraria.models.Produto;

import java.util.*;

public class Catalogo {
    private final Map<String, List<Livro>> porCategoria = new LinkedHashMap<>();

    public Catalogo() {
        carregarExemplo();
    }

    private void carregarExemplo() {
        adicionarLivro(new Livro("L1", "Clean Code", "Programação", "Boas práticas de desenvolvimento", 120.0, 10, false, 0.6));
        adicionarLivro(new Livro("L2", "Effective Java", "Programação", "Padrões e melhores práticas em Java", 150.0, 5, false, 0.7));
        adicionarLivro(new Livro("L3", "Dom Casmurro", "Ficcao", "Clássico brasileiro", 40.0, 8, false, 0.4));
        adicionarLivro(new Livro("L4", "Ebook: Aprenda Python", "Programação", "Versão digital", 30.0, 9999, true, 0.0));
        adicionarLivro(new Livro("L5", "A Menina que Roubava Livros", "Ficcao", "Romance histórico", 60.0, 6, false, 0.5));
        adicionarLivro(new Livro("L6", "Terror em Dois Passos", "Terror", "Histórias curtas de terror", 35.0, 4, false, 0.3));
    }
    /* cria instancia a classe livro com os atributos*/

    public void adicionarLivro(Livro l) {
        porCategoria.computeIfAbsent(l.getCategoria(), k -> new ArrayList<>()).add(l);
    }
    /*adiciona no catalogo com base no atributo de categoria.
    * computeIfAbsent é um metodo do map que verifica se a categoria já existe, se já existe, retorna os ja exixtentes, se nao cria uma nova array e adiciona
    * */
    public Set<String> listarCategorias() {
        return porCategoria.keySet();
    }
    /*
    * retorna um set listando todas as categorias (chave do map)
    * */

    public List<Livro> listarPorCategoria(String categoria) {
        return porCategoria.getOrDefault(categoria, Collections.emptyList());
    }

}
