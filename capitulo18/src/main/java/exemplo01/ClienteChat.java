/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.4 — O cliente: o modelo
 * No livro: arquivo ClienteChat.java
 */
package exemplo01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public class ClienteChat implements AutoCloseable {

    private final Socket socket = new Socket();
    private PrintWriter saida;

    public void conectar(String servidor, int porta, String nome, Consumer<Mensagem> ouvinte) throws IOException {
        socket.connect(new InetSocketAddress(servidor, porta), 3000);
        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        saida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
        saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.ENTRAR, nome, "")));

        Thread.ofVirtual().name("ouvinte-" + nome).start(() -> {
            try (entrada) {
                String linha;
                while ((linha = entrada.readLine()) != null) {
                    Protocolo.interpretar(linha, true).ifPresent(ouvinte);
                }
            } catch (IOException e) {
                // conexão encerrada
            }
            ouvinte.accept(new Mensagem(Mensagem.Tipo.SAIU, "", "conexão encerrada"));
        });
    }

    public void enviar(String texto) {
        if (saida != null && !texto.isBlank()) {
            saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.MSG, "", texto.strip())));
        }
    }

    @Override
    public void close() throws IOException {
        if (saida != null) {
            saida.println(Protocolo.linha(Mensagem.de(Mensagem.Tipo.SAIR)));
        }
        socket.close();
    }
}
