/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 3
 * No livro: arquivo FreteTest.java
 */
package questao3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FreteTest {

    @ParameterizedTest(name = "{0} kg, compra de R$ {1} → frete R$ {2}")
    @CsvSource({
        "1.0, 100.00, 10.00",
        "1.1, 100.00, 18.00",
        "5.0, 100.00, 18.00",
        "6.0, 100.00, 21.00",
        "7.5, 100.00, 25.50",
        "3.0, 299.99, 18.00",
        "3.0, 300.00, 0.00",
        "9.0, 500.00, 0.00"
    })
    void calculoDoFrete(double peso, double compra, double esperado) {
        assertEquals(esperado, Frete.calcular(peso, compra), 0.001);
    }
}
