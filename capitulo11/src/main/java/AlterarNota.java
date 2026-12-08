/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: 3 | 11 | 9,8 | 7 | 5
 */
import java.sql.*;

double lerNota() {
    while (true) {
        try {
            double nota = Double.parseDouble(IO.readln("Nova nota: ").strip().replace(',', '.'));
            if (nota >= 0 && nota <= 10) {
                return nota;
            }
            IO.println("A nota deve estar entre 0 e 10.");
        } catch (NumberFormatException e) {
            IO.println("Digite um número.");
        }
    }
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
         PreparedStatement comando = conexao.prepareStatement("UPDATE alunos SET nota = ? WHERE id = ?")) {
        for (int i = 0; i < 2; i++) {
            int id = Integer.parseInt(IO.readln("Matrícula: ").strip());
            comando.setDouble(1, lerNota());
            comando.setInt(2, id);
            IO.println(comando.executeUpdate() == 1 ? "Nota alterada." : "Aluno não encontrado.");
        }
    }
}
