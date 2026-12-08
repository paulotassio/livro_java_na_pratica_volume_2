/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 1
 * No livro: arquivo UtilitariosTest.java
 */
package questao1;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilitariosTest {

    @Test
    void maiorDeUmaListaDeNumeros() {
        assertEquals(9, Utilitarios.maior(List.of(3, 9, 2)));
    }

    @Test
    void maiorDeUmaListaDeTextos() {
        assertEquals("uva", Utilitarios.maior(List.of("pera", "uva", "abacaxi")));
    }

    @Test
    void listaComUmElemento() {
        assertEquals(42, Utilitarios.maior(List.of(42)));
    }

    @Test
    void maiorNoFinalDaLista() {
        assertEquals(10, Utilitarios.maior(List.of(1, 2, 10)));
    }

    @Test
    void listaVaziaLancaExcecao() {
        List<Integer> vazia = List.of();
        assertThrows(IllegalArgumentException.class, () -> Utilitarios.maior(vazia));
    }
}
