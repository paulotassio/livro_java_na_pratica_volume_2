/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
var usuario = dao.autenticar(login, senha);
new AcessoDAO().registrar(login, usuario.isPresent());
