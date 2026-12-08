/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.4 — Lendo anotações: um validador
 * No livro: arquivo Produto.java
 */
package exemplo04;

public class Produto {

    @NaoVazio
    private String descricao;

    @Faixa(max = 1000)
    private int estoque;

    public Produto(String descricao, int estoque) {
        this.descricao = descricao;
        this.estoque = estoque;
    }
}
