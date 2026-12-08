/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.1 — Caixas de diálogo prontas: Alert
 * Trecho citado no texto do livro: não é um programa completo.
 */
TextInputDialog dialogo = new TextInputDialog("Sem título");
dialogo.setHeaderText("Nome do novo arquivo:");
dialogo.showAndWait().ifPresent(nome -> criarArquivo(nome));

ChoiceDialog<String> escolha = new ChoiceDialog<>("Médio", "Fácil", "Médio", "Difícil");
escolha.setHeaderText("Escolha o nível do jogo:");
String nivel = escolha.showAndWait().orElse("Médio");
