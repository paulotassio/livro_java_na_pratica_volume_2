/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.3 — O modelo
 * No livro: arquivo EstadoCivil.java
 */
package exemplo01;

public enum EstadoCivil {
    SOLTEIRO("Solteiro(a)"), CASADO("Casado(a)"), DIVORCIADO("Divorciado(a)"), VIUVO("Viúvo(a)");

    private final String descricao;

    EstadoCivil(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
