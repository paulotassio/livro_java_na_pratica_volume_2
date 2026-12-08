/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Gabarito — Questão 1
 */
import java.sql.*;

record Livro(String titulo, String autor, int ano, int paginas) {
}

void main() throws SQLException {
    List<Livro> livros = List.of(
            new Livro("Dom Casmurro", "Machado de Assis", 1899, 256),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881, 240),
            new Livro("Vidas Secas", "Graciliano Ramos", 1938, 176),
            new Livro("O Quinze", "Rachel de Queiroz", 1930, 160),
            new Livro("A Hora da Estrela", "Clarice Lispector", 1977, 88));

    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
         Statement comando = conexao.createStatement()) {
        comando.execute("DROP TABLE IF EXISTS livros");
        comando.execute("""
                CREATE TABLE livros (
                    id      INTEGER PRIMARY KEY AUTOINCREMENT,
                    titulo  TEXT NOT NULL,
                    autor   TEXT NOT NULL,
                    ano     INTEGER NOT NULL CHECK (ano BETWEEN 1450 AND 2100),
                    paginas INTEGER NOT NULL
                )""");

        String sql = "INSERT INTO livros (titulo, autor, ano, paginas) VALUES (?, ?, ?, ?)";
        try (PreparedStatement insercao = conexao.prepareStatement(sql)) {
            for (Livro l : livros) {
                insercao.setString(1, l.titulo());
                insercao.setString(2, l.autor());
                insercao.setInt(3, l.ano());
                insercao.setInt(4, l.paginas());
                insercao.executeUpdate();
            }
        }
        IO.println(livros.size() + " livros incluídos.");
    }
}
