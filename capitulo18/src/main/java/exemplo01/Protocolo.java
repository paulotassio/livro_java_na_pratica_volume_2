/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.2 — O protocolo
 * No livro: arquivo Protocolo.java
 */
package exemplo01;

import java.util.Optional;

public final class Protocolo {

    private Protocolo() {
    }

    public static boolean nomeValido(String nome) {
        return nome.matches("[\\p{L}0-9_.-]{2,15}");
    }

    public static String linha(Mensagem m) {
        return switch (m.tipo()) {
            case ENTRAR, BEMVINDO, ENTROU, SAIU -> m.tipo() + " " + m.nome();
            case MSG -> m.nome().isEmpty() ? "MSG " + m.texto() : "MSG " + m.nome() + " " + m.texto();
            case ERRO, USUARIOS -> m.tipo() + " " + m.texto();
            case SAIR -> "SAIR";
        };
    }

    public static Optional<Mensagem> interpretar(String linha, boolean vindaDoServidor) {
        String[] partes = linha.strip().split(" ", 2);
        Mensagem.Tipo tipo;
        try {
            tipo = Mensagem.Tipo.valueOf(partes[0]);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
        String resto = partes.length > 1 ? partes[1] : "";
        return Optional.of(switch (tipo) {
            case ENTRAR, BEMVINDO, ENTROU, SAIU -> new Mensagem(tipo, resto, "");
            case ERRO, USUARIOS -> new Mensagem(tipo, "", resto);
            case SAIR -> Mensagem.de(tipo);
            case MSG -> {
                if (!vindaDoServidor) {
                    yield new Mensagem(tipo, "", resto);
                }
                String[] nomeETexto = resto.split(" ", 2);
                yield new Mensagem(tipo, nomeETexto[0], nomeETexto.length > 1 ? nomeETexto[1] : "");
            }
        });
    }
}
