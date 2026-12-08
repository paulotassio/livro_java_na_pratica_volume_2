/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.3 — O modelo
 * No livro: arquivo Usuario.java
 */
package exemplo01;

public record Usuario(int id, String nome, String login, Sexo sexo, EstadoCivil estadoCivil, String cidade) {

    public Usuario {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        if (login == null || !login.matches("[a-z0-9._]{3,20}")) {
            throw new IllegalArgumentException(
                    "O login deve ter de 3 a 20 letras minúsculas, números, ponto ou sublinhado.");
        }
        if (sexo == null || estadoCivil == null) {
            throw new IllegalArgumentException("Informe o sexo e o estado civil.");
        }
        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Escolha a cidade.");
        }
        nome = nome.strip();
    }

    public Usuario comId(int novoId) {
        return new Usuario(novoId, nome, login, sexo, estadoCivil, cidade);
    }
}
