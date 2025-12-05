package com.loja.livraria.funcional;

import com.loja.livraria.cart.ItemCarrinho;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Módulo funcional: uso de map, filter, reduce, HOFs.
 */
public class FuncoesFuncionais {

    public static List<String> mapToDisplay(List<ItemCarrinho> itens) {
        return itens.stream()
                .map(i -> String.format("%s x%d - R$ %.2f", i.getProduto().getNome(), i.getQuantidade(), i.calcularValor()))
                .collect(Collectors.toList());
    }

    public static double reduzirTotal(List<ItemCarrinho> itens) {
        return itens.stream().mapToDouble(ItemCarrinho::calcularValor).reduce(0.0, Double::sum);
    }

    public static Function<Double, Double> criarDesconto(double pct) {
        return total -> total * (1 - pct);
    }
}
