package com.loja.livraria.estruturado;

import java.util.Scanner;


public class FuncoesEstruturadas {

    public static void mostrarMenuPrincipal() {
        System.out.println("\n=== LOJA - MENU PRINCIPAL ==="); 
        System.out.println("1 - Ver catálogo"); 
        System.out.println("2 - Ver carrinho"); 
        System.out.println("3 - Finalizar compra"); 
        System.out.println("0 - Sair"); 
        System.out.print("Escolha: "); 
    }

    public static void mostrarMenuCategoria() {
        System.out.println("\n--- CATÁLOGO ---"); 
        System.out.println("Digite o número da categoria ou 0 para voltar."); 
    }

    public static int lerOpcao(Scanner scanner) {
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
