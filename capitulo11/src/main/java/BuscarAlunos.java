/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Gabarito — Questão 3
 */
import java.sql.*;

record Aluno(int id, String nome, String turma, double nota) {
}

Aluno lerAluno(ResultSet r) throws SQLException {
    return new Aluno(r.getInt("id"), r.getString("nome"), r.getString("turma"), r.getDouble("nota"));
}

Optional<Aluno> buscarPorId(Connection conexao, int id) throws SQLException {
    try (PreparedStatement comando = conexao.prepareStatement("SELECT * FROM alunos WHERE id = ?")) {
        comando.setInt(1, id);
        try (ResultSet r = comando.executeQuery()) {
            return r.next() ? Optional.of(lerAluno(r)) : Optional.empty();
        }
    }
}

List<Aluno> listarPorTurma(Connection conexao, String turma) throws SQLException {
    List<Aluno> alunos = new ArrayList<>();
    try (PreparedStatement comando = conexao.prepareStatement(
            "SELECT * FROM alunos WHERE turma = ? ORDER BY nome")) {
        comando.setString(1, turma);
        try (ResultSet r = comando.executeQuery()) {
            while (r.next()) {
                alunos.add(lerAluno(r));
            }
        }
    }
    return alunos;
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
         Statement comando = conexao.createStatement()) {
        comando.execute("DROP TABLE IF EXISTS alunos");
        comando.execute("CREATE TABLE alunos (id INTEGER PRIMARY KEY, nome TEXT, turma TEXT, nota REAL)");
        comando.execute("""
                INSERT INTO alunos VALUES (1, 'Ana Souza', '1A', 8.5), (2, 'Bruno Lima', '1B', 6.0),
                                          (3, 'Carla Dias', '1A', 9.5)""");

        IO.println(buscarPorId(conexao, 2));
        IO.println(buscarPorId(conexao, 9).map(Aluno::nome).orElse("Aluno 9 não encontrado"));
        listarPorTurma(conexao, "1A").forEach(IO::println);
    }
}
