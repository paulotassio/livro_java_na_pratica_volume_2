/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.2 — O protocolo
 * No livro: arquivo ProtocoloTest.java
 */
package exemplo01;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProtocoloTest {

    @Test
    void mensagemDoServidorTemNomeETexto() {
        Mensagem m = Protocolo.interpretar("MSG Ana Bom dia, pessoal!", true).orElseThrow();
        assertEquals(new Mensagem(Mensagem.Tipo.MSG, "Ana", "Bom dia, pessoal!"), m);
    }

    @Test
    void mensagemDoClienteTemSoTexto() {
        Mensagem m = Protocolo.interpretar("MSG Bom dia, pessoal!", false).orElseThrow();
        assertEquals("Bom dia, pessoal!", m.texto());
    }

    @Test
    void idaEVolta() {
        Mensagem original = new Mensagem(Mensagem.Tipo.MSG, "Bruno", "Olá!");
        assertEquals(original, Protocolo.interpretar(Protocolo.linha(original), true).orElseThrow());
    }

    @Test
    void listaDeUsuarios() {
        Mensagem m = Protocolo.interpretar("USUARIOS Ana,Bruno,Carla", true).orElseThrow();
        assertEquals(List.of("Ana", "Bruno", "Carla"), m.usuarios());
    }

    @Test
    void nomesEComandosInvalidos() {
        assertTrue(Protocolo.nomeValido("Conceição"));
        assertFalse(Protocolo.nomeValido("Ana Souza"));
        assertFalse(Protocolo.nomeValido("A"));
        assertTrue(Protocolo.interpretar("VOAR alto", true).isEmpty());
    }
}
