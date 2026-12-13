/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
comando.execute("""
        CREATE TABLE IF NOT EXISTS acessos (
            id        INTEGER PRIMARY KEY AUTOINCREMENT,
            login     TEXT NOT NULL,
            data_hora TEXT NOT NULL,
            sucesso   INTEGER NOT NULL
        )""");
