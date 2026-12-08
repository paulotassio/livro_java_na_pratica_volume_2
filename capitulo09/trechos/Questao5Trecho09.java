/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
MenuItem menuEditar = new MenuItem("Editar");
menuEditar.setOnAction(e -> editar());
MenuItem menuExcluir = new MenuItem("Excluir");
menuExcluir.setOnAction(e -> excluir());
tabela.setContextMenu(new ContextMenu(menuEditar, menuExcluir));
