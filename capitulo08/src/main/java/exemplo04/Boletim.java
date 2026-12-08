/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.5 — O padrão MVC
 * No livro: arquivo Boletim.java
 */
package exemplo04;

import java.util.List;

public class Boletim {

    public enum Situacao {
        APROVADO("Aprovado"), RECUPERACAO("Em recuperação"), REPROVADO("Reprovado");

        private final String descricao;

        Situacao(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private final List<Double> notas;

    public Boletim(List<Double> notas) {
        if (notas.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos uma nota.");
        }
        for (double n : notas) {
            if (n < 0 || n > 10) {
                throw new IllegalArgumentException("As notas devem estar entre 0 e 10.");
            }
        }
        this.notas = List.copyOf(notas);
    }

    public double media() {
        return notas.stream().mapToDouble(Double::doubleValue).average().orElseThrow();
    }

    public Situacao situacao() {
        double m = media();
        if (m >= 7) {
            return Situacao.APROVADO;
        }
        return m >= 4 ? Situacao.RECUPERACAO : Situacao.REPROVADO;
    }
}
