/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.4 — Consultando: executeQuery e ResultSet
 */
import java.sql.*;

void main() throws SQLException {
    String sql = """
            SELECT turma, COUNT(*) AS alunos, AVG(nota) AS media, MAX(nota) AS maior
            FROM alunos
            GROUP BY turma
            ORDER BY turma""";
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db");
         Statement comando = conexao.createStatement();
         ResultSet r = comando.executeQuery(sql)) {

        while (r.next()) {
            IO.println("Turma %s: %d aluno(s), média %.2f, maior nota %.1f".formatted(
                    r.getString("turma"), r.getInt("alunos"), r.getDouble("media"), r.getDouble("maior")));
        }
    }
}
