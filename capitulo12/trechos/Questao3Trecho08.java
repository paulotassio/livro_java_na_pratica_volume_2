/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 3
 * Trecho citado no texto do livro: não é um programa completo.
 */
public class CidadeDAO {

    public List<String> listar() {
        List<String> cidades = new ArrayList<>();
        try (Connection conexao = Conexao.abrir();
             Statement comando = conexao.createStatement();
             ResultSet r = comando.executeQuery("SELECT nome FROM cidades ORDER BY nome")) {
            while (r.next()) {
                cidades.add(r.getString("nome"));
            }
            return cidades;
        } catch (SQLException e) {
            throw new DAOException("Não foi possível carregar as cidades.", e);
        }
    }
}
