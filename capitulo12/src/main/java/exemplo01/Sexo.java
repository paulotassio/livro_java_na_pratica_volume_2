/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.3 — O modelo
 * No livro: arquivo Sexo.java
 */
package exemplo01;

public enum Sexo {
    FEMININO("Feminino"), MASCULINO("Masculino");

    private final String descricao;

    Sexo(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
