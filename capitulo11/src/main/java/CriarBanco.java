/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.3 — Criando a tabela
 */
import java.sql.*;

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db");
         Statement comando = conexao.createStatement()) {

        comando.execute("DROP TABLE IF EXISTS alunos");
        comando.execute("""
                CREATE TABLE alunos (
                    id    INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome  TEXT NOT NULL,
                    turma TEXT NOT NULL,
                    nota  REAL CHECK (nota BETWEEN 0 AND 10)
                )""");

        int linhas = comando.executeUpdate("""
                INSERT INTO alunos (nome, turma, nota) VALUES
                    ('Ana Souza', '1A', 8.5),
                    ('Bruno Lima', '1B', 6.0),
                    ('Carla Dias', '1A', 9.5)""");
        IO.println("Tabela criada com " + linhas + " alunos.");
    }
}
