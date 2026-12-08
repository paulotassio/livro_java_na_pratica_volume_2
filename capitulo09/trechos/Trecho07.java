/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.4 — Menus
 * Trecho citado no texto do livro: não é um programa completo.
 */
MenuItem novo = new MenuItem("Novo");
novo.setAccelerator(KeyCombination.keyCombination("Ctrl+N"));
novo.setOnAction(e -> novoProduto());
MenuItem sair = new MenuItem("Sair");
sair.setOnAction(e -> Platform.exit());

Menu arquivo = new Menu("Arquivo");
arquivo.getItems().addAll(novo, new SeparatorMenuItem(), sair);
MenuBar barra = new MenuBar(arquivo, new Menu("Ajuda"));
raiz.setTop(barra);
