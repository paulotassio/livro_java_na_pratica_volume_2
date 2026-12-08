/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 2
 * No livro: arquivo SenhaTest.java
 */
package questao2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SenhaTest {

    @Test
    void senhaComTodasAsRegrasEForte() {
        assertTrue(Senha.forte("Java2026"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Ja2026", "java2026", "JAVA2026", "JavaJava", ""})
    void senhasFracas(String senha) {
        assertFalse(Senha.forte(senha));
    }
}
