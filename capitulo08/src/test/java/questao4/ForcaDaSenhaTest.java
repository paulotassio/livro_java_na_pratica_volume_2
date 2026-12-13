package questao4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ForcaDaSenhaTest {

    @Test
    void curtaEhFraca() {
        assertEquals("fraca", ForcaDaSenha.avaliar("a1!b2"));
    }

    @Test
    void vaziaEhFraca() {
        assertEquals("fraca", ForcaDaSenha.avaliar(""));
    }

    @Test
    void longaSoComLetrasEhMedia() {
        assertEquals("média", ForcaDaSenha.avaliar("abcdefghij"));
    }

    @Test
    void semSimboloEhMedia() {
        assertEquals("média", ForcaDaSenha.avaliar("abcd1234"));
    }

    @Test
    void letrasNumerosESimbolosEhForte() {
        assertEquals("forte", ForcaDaSenha.avaliar("Java@2026"));
    }
}
