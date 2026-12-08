/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 4
 * No livro: arquivo TestaPedido.java
 */
package questao4;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class TestaPedido {

    void main() {
        var fabrica = JPA.fabrica();
        Pedido p = new Pedido("Ana Souza", LocalDate.of(2026, 3, 10));
        p.acrescentar(new ItemPedido("Caderno", 3, 18.90));
        p.acrescentar(new ItemPedido("Caneta", 10, 2.50));
        p.acrescentar(new ItemPedido("Mochila", 1, 129.90));
        fabrica.runInTransaction(em -> em.persist(p));

        String resultado = fabrica.callInTransaction(em -> {
            Pedido lido = em.find(Pedido.class, p.getId());
            return "Pedido %d de %s: R$ %.2f".formatted(lido.getId(), lido.getCliente(), lido.total());
        });
        IO.println(resultado);
        JPA.fechar();
    }
}
