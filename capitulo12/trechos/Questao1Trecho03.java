/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
pesquisa.textProperty().addListener((p, antes, texto) ->
        tabela.setItems(FXCollections.observableArrayList(dao.pesquisar(texto.strip()))));
