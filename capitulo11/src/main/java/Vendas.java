/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Gabarito — Questão 5
 */
import java.sql.*;

void vender(Connection conexao, String codigo, int quantidade) throws SQLException {
    conexao.setAutoCommit(false);
    try (PreparedStatement baixa = conexao.prepareStatement(
                 "UPDATE produtos SET estoque = estoque - ? WHERE codigo = ? AND estoque >= ?");
         PreparedStatement registro = conexao.prepareStatement(
                 "INSERT INTO vendas (codigo, quantidade, data) VALUES (?, ?, ?)")) {
        registro.setString(1, codigo);
        registro.setInt(2, quantidade);
        registro.setString(3, "2026-03-10");
        registro.executeUpdate();

        baixa.setInt(1, quantidade);
        baixa.setString(2, codigo);
        baixa.setInt(3, quantidade);
        if (baixa.executeUpdate() == 0) {
            throw new SQLException("estoque insuficiente de " + codigo);
        }
        conexao.commit();
        IO.println("Venda de " + quantidade + " " + codigo + " registrada.");
    } catch (SQLException e) {
        conexao.rollback();
        IO.println("Venda cancelada: " + e.getMessage());
    } finally {
        conexao.setAutoCommit(true);
    }
}

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
         Statement comando = conexao.createStatement()) {
        comando.execute("DROP TABLE IF EXISTS vendas");
        comando.execute("DROP TABLE IF EXISTS produtos");
        comando.execute("CREATE TABLE produtos (codigo TEXT PRIMARY KEY, nome TEXT, estoque INTEGER)");
        comando.execute("""
                CREATE TABLE vendas (id INTEGER PRIMARY KEY AUTOINCREMENT,
                    codigo TEXT REFERENCES produtos(codigo), quantidade INTEGER, data TEXT)""");
        comando.execute("INSERT INTO produtos VALUES ('CF001', 'Café', 10)");

        vender(conexao, "CF001", 4);
        vender(conexao, "CF001", 20);

        try (ResultSet r = comando.executeQuery(
                "SELECT (SELECT estoque FROM produtos WHERE codigo = 'CF001') AS estoque, COUNT(*) AS vendas FROM vendas")) {
            IO.println("Estoque: " + r.getInt("estoque") + "; vendas registradas: " + r.getInt("vendas"));
        }
    }
}
