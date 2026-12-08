/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.9 — Outros bancos de dados
 * Trecho citado no texto do livro: não é um programa completo.
 */
Connection conexao = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/escola", "usuario", "senha");
