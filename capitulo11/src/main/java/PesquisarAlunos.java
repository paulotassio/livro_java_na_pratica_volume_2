/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.5 — PreparedStatement: comandos com parâmetros
 * Valores digitados no exemplo do livro: ' OR '1'='1 | d
 */
import java.sql.*;

void pesquisar(Connection conexao, String trecho) throws SQLException {
    String sql = "SELECT nome, turma FROM alunos WHERE nome LIKE ? ORDER BY nome";
    try (PreparedStatement comando = conexao.prepareStatement(sql)) {
        comando.setString(1, "%" + trecho + "%");
        try (ResultSet r = comando.executeQuery()) {
            int encontrados = 0;
            while (r.next()) {
                IO.println("  " + r.getString("nome") + " (" + r.getString("turma") + ")");
                encontrados++;
            }
            IO.println("  " + encontrados + " aluno(s) encontrado(s).");
        }
    }
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db")) {
        for (int i = 0; i < 2; i++) {
            pesquisar(conexao, IO.readln("Pesquisar: "));
        }
    }
}
