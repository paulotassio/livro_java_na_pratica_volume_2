/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.4 — Consultando: executeQuery e ResultSet
 */
import java.sql.*;

void main() throws SQLException {
    String sql = "SELECT id, nome, turma, nota FROM alunos ORDER BY nome";
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db");
         Statement comando = conexao.createStatement();
         ResultSet resultado = comando.executeQuery(sql)) {

        while (resultado.next()) {
            int id = resultado.getInt("id");
            String nome = resultado.getString("nome");
            String turma = resultado.getString("turma");
            double nota = resultado.getDouble("nota");
            IO.println("%d  %-12s %s  %4.1f".formatted(id, nome, turma, nota));
        }
    }
}
