/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
Optional<Usuario> resultado = dao.autenticar(login, campoSenha.getText());
new AcessoDAO().registrar(login, resultado.isPresent());
