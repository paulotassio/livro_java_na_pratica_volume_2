/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 3
 * Trecho citado no texto do livro: não é um programa completo.
 */
comando.execute("CREATE TABLE IF NOT EXISTS cidades (id INTEGER PRIMARY KEY, nome TEXT NOT NULL UNIQUE)");
comando.execute("""
        INSERT OR IGNORE INTO cidades (nome) VALUES ('Belém'), ('Castanhal'), ('Fortaleza'),
            ('João Pessoa'), ('Mãe do Rio'), ('Natal'), ('Recife'), ('Salvador'), ('Santa Maria')""");
