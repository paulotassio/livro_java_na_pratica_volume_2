/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 4
 * No livro: arquivo BibliotecaTest.java
 */
package questao4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BibliotecaTest {

    private Biblioteca bib;
    private final Leitor ana = new Leitor("Ana");
    private final Leitor bruno = new Leitor("Bruno");

    @BeforeEach
    void preparar() {
        bib = new Biblioteca();
        bib.cadastrar(new Livro("L01", "Vidas Secas"));
    }

    @Test
    void livroDisponivelEEmprestado() {
        assertEquals(Resultado.EMPRESTADO, bib.emprestar("L01", ana));
        assertEquals(ana, bib.comQuem("L01").orElseThrow());
    }

    @Test
    void livroEmprestadoColocaOLeitorNaFila() {
        bib.emprestar("L01", ana);
        assertEquals(Resultado.NA_FILA, bib.emprestar("L01", bruno));
        assertEquals(ana, bib.comQuem("L01").orElseThrow());
    }

    @Test
    void livroInexistente() {
        assertEquals(Resultado.LIVRO_INEXISTENTE, bib.emprestar("L99", ana));
        assertTrue(bib.comQuem("L99").isEmpty());
    }

    @Test
    void devolucaoPassaOLivroAoProximoDaFila() {
        bib.emprestar("L01", ana);
        bib.emprestar("L01", bruno);
        bib.devolver("L01");
        assertEquals(bruno, bib.comQuem("L01").orElseThrow());
    }

    @Test
    void devolucaoSemFilaDeixaOLivroDisponivel() {
        bib.emprestar("L01", ana);
        bib.devolver("L01");
        assertTrue(bib.comQuem("L01").isEmpty());
    }
}
