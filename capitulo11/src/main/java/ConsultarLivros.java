/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: machado
 */
import java.sql.*;

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
         Statement comando = conexao.createStatement()) {

        try (ResultSet r = comando.executeQuery("SELECT COUNT(*) AS total, AVG(paginas) AS media FROM livros")) {
            r.next();
            IO.println("%d livros, com %.0f páginas em média.".formatted(r.getInt("total"), r.getDouble("media")));
        }
        try (ResultSet r = comando.executeQuery("SELECT titulo, ano FROM livros ORDER BY ano LIMIT 1")) {
            r.next();
            IO.println("Mais antigo: " + r.getString("titulo") + " (" + r.getInt("ano") + ")");
        }

        String autor = IO.readln("Autor: ").strip();
        try (PreparedStatement pesquisa = conexao.prepareStatement(
                "SELECT titulo, ano FROM livros WHERE autor LIKE ? ORDER BY ano")) {
            pesquisa.setString(1, "%" + autor + "%");
            try (ResultSet r = pesquisa.executeQuery()) {
                while (r.next()) {
                    IO.println("  " + r.getString("titulo") + " (" + r.getInt("ano") + ")");
                }
            }
        }
    }
}
