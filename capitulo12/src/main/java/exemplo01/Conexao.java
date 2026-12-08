/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.4 — A conexão e a criação do banco
 * No livro: arquivo Conexao.java
 */
package exemplo01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class Conexao {

    private static String url = "jdbc:sqlite:usuarios.db";

    private Conexao() {
    }

    public static void usarBanco(String arquivo) {
        url = "jdbc:sqlite:" + arquivo;
    }

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(url);
    }

    public static void prepararBanco() {
        boolean vazio;
        try (Connection conexao = abrir(); Statement comando = conexao.createStatement()) {
            comando.execute("""
                    CREATE TABLE IF NOT EXISTS usuarios (
                        id           INTEGER PRIMARY KEY AUTOINCREMENT,
                        nome         TEXT NOT NULL,
                        login        TEXT NOT NULL UNIQUE,
                        sal          TEXT NOT NULL,
                        senha        TEXT NOT NULL,
                        sexo         TEXT NOT NULL,
                        estado_civil TEXT NOT NULL,
                        cidade       TEXT NOT NULL
                    )""");
            try (ResultSet r = comando.executeQuery("SELECT COUNT(*) FROM usuarios")) {
                vazio = r.getInt(1) == 0;
            }
        } catch (SQLException e) {
            throw new DAOException("Não foi possível preparar o banco de dados.", e);
        }
        if (vazio) {
            new UsuarioDAO().incluir(new Usuario(0, "Administrador", "admin",
                    Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Recife"), "admin123");
        }
    }
}
