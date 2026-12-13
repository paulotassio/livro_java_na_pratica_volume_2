/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
public class MensagemDAO {

    private static final String URL = "jdbc:sqlite:chat.db";

    public MensagemDAO() {
        try (Connection c = DriverManager.getConnection(URL); Statement s = c.createStatement()) {
            s.execute("""
                    CREATE TABLE IF NOT EXISTS mensagens (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nome TEXT NOT NULL, texto TEXT NOT NULL, data_hora TEXT NOT NULL)""");
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível preparar o banco do chat.", e);
        }
    }

    public void gravar(String nome, String texto) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(
                     "INSERT INTO mensagens (nome, texto, data_hora) VALUES (?, ?, ?)")) {
            p.setString(1, nome);
            p.setString(2, texto);
            p.setString(3, LocalDateTime.now().withNano(0).toString());
            p.executeUpdate();
        } catch (SQLException e) {
            IO.println("Aviso: mensagem não gravada no histórico: " + e.getMessage());
        }
    }

    public Map<String, Integer> contagemPorUsuario() {
        Map<String, Integer> contagem = new TreeMap<>();
        try (Connection c = DriverManager.getConnection(URL); Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT nome, COUNT(*) AS total FROM mensagens GROUP BY nome")) {
            while (r.next()) {
                contagem.put(r.getString("nome"), r.getInt("total"));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível ler o histórico.", e);
        }
        return contagem;
    }
}
