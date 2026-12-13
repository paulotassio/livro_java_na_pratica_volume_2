/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
usuarios = campoPesquisa.getText().isBlank() ? dao.listar() : dao.pesquisar(campoPesquisa.getText().strip());
