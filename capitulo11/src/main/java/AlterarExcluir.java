/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.6 — Alterando e excluindo
 */
import java.sql.*;

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db")) {

        try (PreparedStatement comando = conexao.prepareStatement(
                "UPDATE alunos SET nota = ? WHERE id = ?")) {
            comando.setDouble(1, 7.0);
            comando.setInt(2, 2);
            IO.println("Alterados: " + comando.executeUpdate());
        }

        try (PreparedStatement comando = conexao.prepareStatement("DELETE FROM alunos WHERE id = ?")) {
            comando.setInt(1, 4);
            IO.println("Excluídos: " + comando.executeUpdate());
            IO.println("Excluídos de novo: " + comando.executeUpdate());
        }

        try (Statement comando = conexao.createStatement();
             ResultSet r = comando.executeQuery("SELECT nome, nota FROM alunos ORDER BY id")) {
            while (r.next()) {
                IO.println(r.getString("nome") + ": " + r.getDouble("nota"));
            }
        }
    }
}
