/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 5
 * No livro: arquivo ExtremosTest.java
 */
package questao5;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExtremosTest {

    @Test
    void numerosPositivos() {
        var par = Extremos.menorEMaior(List.of(7, 3, 12, 5));
        assertAll(
                () -> assertEquals(3, par.primeiro()),
                () -> assertEquals(12, par.segundo()));
    }

    @Test
    void numerosNegativos() {
        var par = Extremos.menorEMaior(List.of(-4, -10, -1));
        assertAll(
                () -> assertEquals(-10, par.primeiro()),
                () -> assertEquals(-1, par.segundo()));
    }

    @Test
    void todosIguais() {
        var par = Extremos.menorEMaior(List.of(5, 5, 5));
        assertEquals(new Par<>(5, 5), par);
    }
}
