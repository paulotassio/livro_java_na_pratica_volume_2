/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.8 — Tratando os erros do banco
 */
import java.sql.*;

void incluir(Connection conexao, String nome, String turma, double nota) {
    String sql = "INSERT INTO alunos (nome, turma, nota) VALUES (?, ?, ?)";
    try (PreparedStatement comando = conexao.prepareStatement(sql)) {
        comando.setString(1, nome);
        comando.setString(2, turma);
        comando.setDouble(3, nota);
        comando.executeUpdate();
        IO.println("Incluído: " + nome);
    } catch (SQLException e) {
        IO.println("Não foi possível incluir " + nome + ". Confira os dados e tente de novo.");
        IO.println("  (detalhe técnico: " + e.getMessage() + ")");
    }
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db")) {
        incluir(conexao, "Elaine Costa", "1C", 8.0);
        incluir(conexao, "Fábio Ramos", null, 7.0);
        incluir(conexao, "Gabi Moura", "1C", 12.0);
    }
}
