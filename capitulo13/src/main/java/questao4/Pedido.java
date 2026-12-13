/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 4
 * No livro: arquivo Pedido.java
 */
package questao4;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String cliente;
    private LocalDate data;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedido> itens = new ArrayList<>();

    protected Pedido() {
    }

    public Pedido(String cliente, LocalDate data) {
        this.cliente = cliente;
        this.data = data;
    }

    public void acrescentar(ItemPedido item) {
        itens.add(item);
        item.setPedido(this);
    }

    public double total() {
        return itens.stream().mapToDouble(ItemPedido::subtotal).sum();
    }

    public Integer getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }
}
