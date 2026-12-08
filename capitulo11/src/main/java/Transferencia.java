/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.7 — Transações
 */
import java.sql.*;

void transferir(Connection conexao, int origem, int destino, double valor) throws SQLException {
    conexao.setAutoCommit(false);
    try (PreparedStatement debito = conexao.prepareStatement(
                 "UPDATE contas SET saldo = saldo - ? WHERE numero = ?");
         PreparedStatement credito = conexao.prepareStatement(
                 "UPDATE contas SET saldo = saldo + ? WHERE numero = ?")) {
        debito.setDouble(1, valor);
        debito.setInt(2, origem);
        debito.executeUpdate();

        credito.setDouble(1, valor);
        credito.setInt(2, destino);
        if (credito.executeUpdate() == 0) {
            throw new SQLException("A conta " + destino + " não existe.");
        }
        conexao.commit();
        IO.println("Transferência de R$ %.2f concluída.".formatted(valor));
    } catch (SQLException e) {
        conexao.rollback();
        IO.println("Transferência cancelada: " + e.getMessage());
    } finally {
        conexao.setAutoCommit(true);
    }
}

void mostrarSaldos(Connection conexao) throws SQLException {
    try (Statement comando = conexao.createStatement();
         ResultSet r = comando.executeQuery("SELECT numero, saldo FROM contas ORDER BY numero")) {
        while (r.next()) {
            IO.println("  Conta %d: R$ %.2f".formatted(r.getInt("numero"), r.getDouble("saldo")));
        }
    }
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db");
         Statement comando = conexao.createStatement()) {
        comando.execute("DROP TABLE IF EXISTS contas");
        comando.execute("CREATE TABLE contas (numero INTEGER PRIMARY KEY, saldo REAL NOT NULL CHECK (saldo >= 0))");
        comando.execute("INSERT INTO contas VALUES (1, 500), (2, 100)");

        transferir(conexao, 1, 2, 200);
        transferir(conexao, 1, 9, 50);
        transferir(conexao, 2, 1, 1000);
        mostrarSaldos(conexao);
    }
}
