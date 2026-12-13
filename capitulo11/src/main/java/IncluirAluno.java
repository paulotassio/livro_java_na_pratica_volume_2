/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.5 — PreparedStatement: comandos com parâmetros
 * Valores digitados no exemplo do livro: Davi D'Ávila | 1B | 7,5
 */
import java.sql.*;

void main() throws SQLException {
    String nome = IO.readln("Nome: ").strip();
    String turma = IO.readln("Turma: ").strip().toUpperCase();
    double nota = Double.parseDouble(IO.readln("Nota: ").strip().replace(',', '.'));

    String sql = "INSERT INTO alunos (nome, turma, nota) VALUES (?, ?, ?)";
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db");
         PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        comando.setString(1, nome);
        comando.setString(2, turma);
        comando.setDouble(3, nota);
        comando.executeUpdate();

        try (ResultSet chaves = comando.getGeneratedKeys()) {
            chaves.next();
            IO.println("Aluno incluído com o id " + chaves.getInt(1) + ".");
        }
    }
}
