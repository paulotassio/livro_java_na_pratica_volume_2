/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.5 — O DAO
 * No livro: arquivo UsuarioDAO.java
 */
package exemplo01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDAO {

    private static final String COLUNAS = "id, nome, login, sexo, estado_civil, cidade";

    public Usuario incluir(Usuario u, String senha) {
        Senhas.validar(senha);
        String sal = Senhas.novoSal();
        String sql = "INSERT INTO usuarios (nome, login, sal, senha, sexo, estado_civil, cidade) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            comando.setString(1, u.nome());
            comando.setString(2, u.login());
            comando.setString(3, sal);
            comando.setString(4, Senhas.resumo(senha, sal));
            comando.setString(5, u.sexo().name());
            comando.setString(6, u.estadoCivil().name());
            comando.setString(7, u.cidade());
            comando.executeUpdate();
            try (ResultSet chaves = comando.getGeneratedKeys()) {
                chaves.next();
                return u.comId(chaves.getInt(1));
            }
        } catch (SQLException e) {
            throw traduzir(e, "incluir");
        }
    }

    public void alterar(Usuario u) {
        String sql = "UPDATE usuarios SET nome = ?, login = ?, sexo = ?, estado_civil = ?, cidade = ? WHERE id = ?";
        try (Connection conexao = Conexao.abrir(); PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, u.nome());
            comando.setString(2, u.login());
            comando.setString(3, u.sexo().name());
            comando.setString(4, u.estadoCivil().name());
            comando.setString(5, u.cidade());
            comando.setInt(6, u.id());
            if (comando.executeUpdate() == 0) {
                throw new DAOException("O usuário " + u.id() + " não existe mais.");
            }
        } catch (SQLException e) {
            throw traduzir(e, "alterar");
        }
    }

    public void alterarSenha(int id, String novaSenha) {
        Senhas.validar(novaSenha);
        String sal = Senhas.novoSal();
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "UPDATE usuarios SET sal = ?, senha = ? WHERE id = ?")) {
            comando.setString(1, sal);
            comando.setString(2, Senhas.resumo(novaSenha, sal));
            comando.setInt(3, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            throw traduzir(e, "alterar a senha");
        }
    }

    public boolean excluir(int id) {
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement("DELETE FROM usuarios WHERE id = ?")) {
            comando.setInt(1, id);
            return comando.executeUpdate() == 1;
        } catch (SQLException e) {
            throw traduzir(e, "excluir");
        }
    }

    public Optional<Usuario> buscarPorId(int id) {
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "SELECT " + COLUNAS + " FROM usuarios WHERE id = ?")) {
            comando.setInt(1, id);
            try (ResultSet r = comando.executeQuery()) {
                return r.next() ? Optional.of(lerUsuario(r)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw traduzir(e, "consultar");
        }
    }

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "SELECT " + COLUNAS + " FROM usuarios ORDER BY nome");
             ResultSet r = comando.executeQuery()) {
            while (r.next()) {
                usuarios.add(lerUsuario(r));
            }
            return usuarios;
        } catch (SQLException e) {
            throw traduzir(e, "listar");
        }
    }

    public Optional<Usuario> autenticar(String login, String senha) {
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "SELECT " + COLUNAS + ", sal, senha FROM usuarios WHERE login = ?")) {
            comando.setString(1, login);
            try (ResultSet r = comando.executeQuery()) {
                if (r.next() && Senhas.resumo(senha, r.getString("sal")).equals(r.getString("senha"))) {
                    return Optional.of(lerUsuario(r));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw traduzir(e, "verificar o login");
        }
    }

    private Usuario lerUsuario(ResultSet r) throws SQLException {
        return new Usuario(r.getInt("id"), r.getString("nome"), r.getString("login"),
                Sexo.valueOf(r.getString("sexo")), EstadoCivil.valueOf(r.getString("estado_civil")),
                r.getString("cidade"));
    }

    private DAOException traduzir(SQLException e, String operacao) {
        if (e.getMessage().contains("UNIQUE constraint failed: usuarios.login")) {
            return new DAOException("Já existe um usuário com esse login.", e);
        }
        return new DAOException("Erro no banco de dados ao " + operacao + " o usuário.", e);
    }
}
