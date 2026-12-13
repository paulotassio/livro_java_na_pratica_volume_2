/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
public List<Usuario> pesquisar(String trecho) {
    List<Usuario> usuarios = new ArrayList<>();
    try (Connection conexao = Conexao.abrir();
         PreparedStatement comando = conexao.prepareStatement(
                 "SELECT " + COLUNAS + " FROM usuarios WHERE nome LIKE ? OR login LIKE ? ORDER BY nome")) {
        comando.setString(1, "%" + trecho + "%");
        comando.setString(2, "%" + trecho + "%");
        try (ResultSet r = comando.executeQuery()) {
            while (r.next()) {
                usuarios.add(lerUsuario(r));
            }
        }
        return usuarios;
    } catch (SQLException e) {
        throw traduzir(e, "pesquisar");
    }
}
