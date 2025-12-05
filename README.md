Loja Livraria (Console) - Projeto Java
=====================================

Descrição:
- Projeto Java console que implementa uma loja de livros com:
  * Catálogo por categorias
  * Menu principal e submenus
  * Adicionar/Remover itens do carrinho
  * Voltar entre menus
  * Finalizar compra (simulado)
- Arquitetura: pacotes com separação entre models, cart, catalog, funcional e estruturado.

Como compilar e rodar:
1) Na pasta src, executar:
   javac com/loja/livraria/**/*.java

2) Executar:
   java com.loja.livraria.main.Main

Observações:
- O catálogo é carregado por código (método carregarExemplo). Pode-se adaptar para ler JSON.
- O projeto demonstra paradigmas: OO (classes e herança), funcional (streams, map/filter/reduce, HOFs) e estruturado (menus, switch).
