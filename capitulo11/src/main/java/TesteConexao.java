/*
 * Java na prática — Volume 2
 * Capítulo 11 — Banco de dados com JDBC
 * Seção 11.2 — A JDBC e o driver
 */
import java.sql.*;

void main() throws SQLException {
    try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:escola.db")) {
        DatabaseMetaData info = conexao.getMetaData();
        IO.println("Conectado ao " + info.getDatabaseProductName() + " " + info.getDatabaseProductVersion());
        IO.println("Driver: " + info.getDriverName() + " " + info.getDriverVersion());
    }
}
