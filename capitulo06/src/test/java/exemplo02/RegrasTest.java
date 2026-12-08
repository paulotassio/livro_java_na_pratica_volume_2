/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.7 — Testes parametrizados
 * No livro: arquivo RegrasTest.java
 */
package exemplo02;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class RegrasTest {

    @ParameterizedTest
    @ValueSource(ints = {2024, 2000, 1600, 2028})
    void anosBissextos(int ano) {
        assertTrue(Regras.bissexto(ano));
    }

    @ParameterizedTest
    @ValueSource(ints = {2025, 1900, 2100})
    void anosNaoBissextos(int ano) {
        assertFalse(Regras.bissexto(ano));
    }

    @ParameterizedTest(name = "média {0}, {1} faltas em {2} aulas → {3}")
    @CsvSource({
        "8.0,  0, 40, aprovado",
        "7.0, 10, 40, aprovado",
        "6.9,  2, 40, recuperação",
        "4.0,  0, 40, recuperação",
        "3.9,  0, 40, reprovado",
        "9.5, 11, 40, reprovado por falta",
        "0.0, 40, 40, reprovado por falta",
        "10.0, 0, 40, aprovado"
    })
    void situacaoDoAluno(double media, int faltas, int aulas, String esperada) {
        assertEquals(esperada, Regras.situacao(media, faltas, aulas));
    }
}
