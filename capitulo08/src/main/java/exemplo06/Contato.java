/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.7 — Exemplo completo: agenda de contatos
 * No livro: arquivo Contato.java
 */
package exemplo06;

public record Contato(String nome, String telefone, String email) {

    public Contato {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (!telefone.matches("[0-9 ()-]{8,16}")) {
            throw new IllegalArgumentException("Telefone inválido: use só números, espaços, parênteses e hífen.");
        }
        if (!email.isBlank() && !email.matches("[^@ ]+@[^@ ]+\\.[^@ ]+")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
        nome = nome.strip();
    }

    @Override
    public String toString() {
        return nome;
    }
}
