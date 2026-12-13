package exemplo02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void lancheSemAdicionais() {
        Pedido p = new Pedido("X-Burguer", 2);
        assertEquals(36.00, p.total(), 0.001);
    }

    @Test
    void adicionaisEntramNoPrecoDeCadaLanche() {
        Pedido p = new Pedido("X-Salada", 2);
        p.adicionar("Bacon");
        p.adicionar("Ovo");
        assertEquals(26.50, p.precoUnitario(), 0.001);
        assertEquals(53.00, p.total(), 0.001);
    }

    @Test
    void entregaSomaATaxaUmaVez() {
        Pedido p = new Pedido("Misto quente", 3);
        p.setEntrega(true);
        assertEquals(33.00, p.total(), 0.001);
    }

    @Test
    void quantidadeZeroNaoEhAceita() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido("X-Tudo", 0));
    }
}
