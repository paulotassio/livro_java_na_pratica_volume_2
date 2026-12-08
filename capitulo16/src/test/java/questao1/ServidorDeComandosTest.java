/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 1
 * No livro: arquivo ServidorDeComandosTest.java
 */
package questao1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServidorDeComandosTest {

    @Test
    void soma() {
        assertEquals("5.0", ServidorDeComandos.responder("SOMA 2 3"));
        assertEquals("-1.5", ServidorDeComandos.responder("SOMA 1 -2.5"));
    }

    @Test
    void somaInvalida() {
        assertEquals("ERRO use SOMA a b", ServidorDeComandos.responder("SOMA 2"));
        assertEquals("ERRO use SOMA a b", ServidorDeComandos.responder("SOMA dois 3"));
    }

    @Test
    void maiusculas() {
        assertEquals("AÇÃO E REAÇÃO", ServidorDeComandos.responder("MAIUSCULAS ação e reação"));
    }

    @Test
    void comandosEmMinusculas() {
        assertEquals("OLÁ", ServidorDeComandos.responder("maiusculas olá"));
        assertEquals("ATÉ LOGO", ServidorDeComandos.responder("sair"));
    }

    @Test
    void hora() {
        assertTrue(ServidorDeComandos.responder("HORA").matches("\\d{2}:\\d{2}"));
    }

    @Test
    void sair() {
        assertEquals("ATÉ LOGO", ServidorDeComandos.responder("SAIR"));
    }

    @Test
    void comandoDesconhecido() {
        assertEquals("ERRO comando desconhecido", ServidorDeComandos.responder("VOAR"));
        assertEquals("ERRO comando desconhecido", ServidorDeComandos.responder(""));
    }
}
