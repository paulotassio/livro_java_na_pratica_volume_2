/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
public record Acesso(String login, String dataHora, boolean sucesso) {
}

public class AcessoDAO {

    public void registrar(String login, boolean sucesso) {
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "INSERT INTO acessos (login, data_hora, sucesso) VALUES (?, ?, ?)")) {
            comando.setString(1, login);
            comando.setString(2, LocalDateTime.now().withNano(0).toString());
            comando.setBoolean(3, sucesso);
            comando.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("Não foi possível registrar o acesso.", e);
        }
    }

    public List<Acesso> ultimos(int quantidade) {
        List<Acesso> acessos = new ArrayList<>();
        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(
                     "SELECT login, data_hora, sucesso FROM acessos ORDER BY id DESC LIMIT ?")) {
            comando.setInt(1, quantidade);
            try (ResultSet r = comando.executeQuery()) {
                while (r.next()) {
                    acessos.add(new Acesso(r.getString("login"), r.getString("data_hora"), r.getBoolean("sucesso")));
                }
            }
            return acessos;
        } catch (SQLException e) {
            throw new DAOException("Não foi possível consultar os acessos.", e);
        }
    }
}
