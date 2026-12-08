/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.5 — PreparedStatement: comandos com parâmetros
 * Trecho citado no texto do livro: não é um programa completo.
 */
String sql = "SELECT * FROM alunos WHERE nome = '" + nome + "'";
