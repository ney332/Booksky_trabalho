package com.loja.livraria.main;

import com.loja.livraria.catalog.Catalogo;
import com.loja.livraria.cart.Carrinho;
import com.loja.livraria.estruturado.FuncoesEstruturadas;
import com.loja.livraria.funcional.FuncoesFuncionais;
import com.loja.livraria.models.Produto;
import com.loja.livraria.models.Livro;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Aplicação console com menus, catálogo por categorias (A), opção de voltar e finalizar compra.
 */
public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        Carrinho carrinho = new Carrinho();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            FuncoesEstruturadas.mostrarMenuPrincipal();
            int opc = FuncoesEstruturadas.lerOpcao(scanner);
            switch (opc) {
                case 1:
                    // Ver catálogo -> submenu de categorias
                    mostrarCatalogo(catalogo, carrinho, scanner);
                    break;
                case 2:
                    verCarrinho(carrinho, scanner);
                    break;
                case 3:
                    finalizarCompra(carrinho, scanner);
                    break;
                case 0:
                    System.out.println("Saindo. Obrigado pela visita!");
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void mostrarCatalogo(Catalogo catalogo, Carrinho carrinho, Scanner scanner) {
        while (true) {
            System.out.println("\n--- CATEGORIAS ---");
            int idx = 1;
            for (String cat : catalogo.listarCategorias()) {
                System.out.println(idx + " - " + cat);
                idx++;
            }
            System.out.println("0 - Voltar");
            System.out.print("Escolha a categoria: ");
            int escolha = FuncoesEstruturadas.lerOpcao(scanner);
            if (escolha == 0) return;
            List<String> cats = catalogo.listarCategorias().stream().toList();
            if (escolha < 1 || escolha > cats.size()) {
                System.out.println("Categoria inválida.");
                continue;
            }
            String categoria = cats.get(escolha - 1);
            listarLivrosCategoria(catalogo, categoria, carrinho, scanner);
        }
    }

    private static void listarLivrosCategoria(Catalogo catalogo, String categoria, Carrinho carrinho, Scanner scanner) {
        List<Livro> livros = catalogo.listarPorCategoria(categoria);
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro nesta categoria.");
            return;
        }
        while (true) {
            System.out.println("\n--- Livros: " + categoria + " ---");
            for (int i = 0; i < livros.size(); i++) {
                Livro l = livros.get(i);
                System.out.printf("%d) %s - R$ %.2f (id=%s) - estoque: %d\n", i+1, l.getNome(), l.getPreco(), l.getId(), l.getEstoque());
            }
            System.out.println("0 - Voltar");
            System.out.print("Escolha o número do livro para adicionar ao carrinho: ");
            int escolha = FuncoesEstruturadas.lerOpcao(scanner);
            if (escolha == 0) return;
            if (escolha < 1 || escolha > livros.size()) {
                System.out.println("Opção inválida.");
                continue;
            }
            Livro selecionado = livros.get(escolha - 1);
            System.out.print("Quantidade: ");
            int qtd = FuncoesEstruturadas.lerOpcao(scanner);
            if (qtd <= 0) {
                System.out.println("Quantidade inválida.");
                continue;
            }
            carrinho.adicionarProduto(selecionado, qtd);
            System.out.println("Livro adicionado ao carrinho: " + selecionado.getNome());
            System.out.print("Deseja continuar nessa categoria? (s/n): ");
            String cont = scanner.nextLine().trim().toLowerCase();
            if (!cont.equals("s")) return;
        }
    }

    private static void verCarrinho(Carrinho carrinho, Scanner scanner) {
        System.out.println("\n=== CARRINHO ===");
        List<String> display = FuncoesFuncionais.mapToDisplay(carrinho.getItens());
        if (display.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }
        display.forEach(System.out::println);
        System.out.println("Total: R$ " + String.format("%.2f", carrinho.calcularTotal()));
        System.out.println("0 - Voltar | 1 - Remover item por id | 2 - Limpar carrinho");
        System.out.print("Escolha: ");
        int opc = FuncoesEstruturadas.lerOpcao(scanner);
        if (opc == 1) {
            System.out.print("Digite o id do produto a remover: ");
            String id = scanner.nextLine().trim();
            carrinho.removerProdutoPorId(id);
            System.out.println("Removido (se existia).");
        } else if (opc == 2) {
            carrinho.limpar();
            System.out.println("Carrinho limpo.");
        } else {
            // voltar
        }
    }

    private static void finalizarCompra(Carrinho carrinho, Scanner scanner) {
        System.out.println("\n=== FINALIZAR COMPRA ===");
        if (carrinho.getItens().isEmpty()) {
            System.out.println("Carrinho vazio. Não é possível finalizar.");
            return;
        }
        double total = carrinho.calcularTotal();
        System.out.println("Total a pagar: R$ " + String.format("%.2f", total));
        System.out.println("Escolha a forma de pagamento: 1-Cartao | 2-Boleto | 3-Pix | 0-Voltar");
        int opc = FuncoesEstruturadas.lerOpcao(scanner);
        switch (opc) {
            case 1:
                System.out.println("Processando pagamento no cartão... (simulado)");
                break;
            case 2:
                System.out.println("Gerando boleto... (simulado)");
                break;
            case 3:
                System.out.println("Pix recebido! (simulado)");
                break;
            case 0:
                System.out.println("Voltando ao menu.");
                return;
            default:
                System.out.println("Opção inválida.");
                return;
        }
        // exemplo de aplicar desconto usando função que retorna função (funcional)
        var desconto = FuncoesFuncionais.criarDesconto(0.05); // 5% exemplo
        double totalComDesconto = desconto.apply(total);
        System.out.println("Total com desconto (5%): R$ " + String.format("%.2f", totalComDesconto));
        System.out.print("Confirmar compra? (s/n): ");
        String conf = scanner.nextLine().trim().toLowerCase();
        if (conf.equals("s")) {
            System.out.println("Compra confirmada! Obrigado.");
            carrinho.limpar();
        } else {
            System.out.println("Compra cancelada.");
        }
    }
}
