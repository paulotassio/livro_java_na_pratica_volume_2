/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 4
 * No livro: arquivo ItemPedido.java
 */
package questao4;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String produto;
    private int quantidade;
    private double precoUnitario;

    @ManyToOne
    private Pedido pedido;

    protected ItemPedido() {
    }

    public ItemPedido(String produto, int quantidade, double precoUnitario) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public double subtotal() {
        return quantidade * precoUnitario;
    }

    void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
