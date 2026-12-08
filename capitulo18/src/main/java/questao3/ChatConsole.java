/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 3
 * No livro: arquivo ChatConsole.java
 */
package questao3;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class ChatConsole {

    void main() throws Exception {
        String nome = IO.readln("Seu nome: ").strip();
        try (ClienteChat cliente = new ClienteChat()) {
            cliente.conectar("localhost", 5000, nome, m -> {
                switch (m.tipo()) {
                    case MSG -> IO.println(m.nome() + ": " + m.texto());
                    case ENTROU -> IO.println("* " + m.nome() + " entrou");
                    case SAIU -> IO.println(m.nome().isEmpty() ? "* conexão encerrada" : "* " + m.nome() + " saiu");
                    case ERRO -> IO.println("* erro: " + m.texto());
                    case USUARIOS -> IO.println("* conectados: " + String.join(", ", m.usuarios()));
                    default -> { }
                }
            });
            while (true) {
                String linha = IO.readln();
                if (linha == null || linha.strip().equals("/sair")) {
                    break;
                }
                cliente.enviar(linha);
            }
        }
    }
}
