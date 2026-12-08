/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.2 — O protocolo
 * No livro: arquivo Mensagem.java
 */
package exemplo01;

import java.util.List;

public record Mensagem(Tipo tipo, String nome, String texto) {

    public enum Tipo {
        ENTRAR, MSG, SAIR, BEMVINDO, ERRO, ENTROU, SAIU, USUARIOS
    }

    public static Mensagem de(Tipo tipo) {
        return new Mensagem(tipo, "", "");
    }

    public List<String> usuarios() {
        return texto.isEmpty() ? List.of() : List.of(texto.split(","));
    }
}
