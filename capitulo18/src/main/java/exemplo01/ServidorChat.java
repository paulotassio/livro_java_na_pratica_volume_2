/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.3 — O servidor
 * No livro: arquivo ServidorChat.java
 */
package exemplo01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServidorChat {

    private final ServerSocket servidor;
    private final Map<String, PrintWriter> conectados = new ConcurrentHashMap<>();

    public ServidorChat(int porta) throws IOException {
        servidor = new ServerSocket(porta);
    }

    public int getPorta() {
        return servidor.getLocalPort();
    }

    public void executar() {
        try (servidor; ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            while (!servidor.isClosed()) {
                Socket socket = servidor.accept();
                executor.submit(() -> atender(socket));
            }
        } catch (IOException e) {
            if (!servidor.isClosed()) {
                IO.println("Erro no servidor: " + e.getMessage());
            }
        }
    }

    public void parar() throws IOException {
        servidor.close();
    }

    private void atender(Socket socket) {
        String nome = null;
        try (socket;
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter saida = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            nome = identificar(entrada, saida);
            if (nome == null) {
                return;
            }
            enviarATodos(new Mensagem(Mensagem.Tipo.ENTROU, nome, ""));
            enviarListaDeUsuarios();

            String linha;
            while ((linha = entrada.readLine()) != null) {
                var mensagem = Protocolo.interpretar(linha, false);
                if (mensagem.isEmpty()) {
                    continue;
                }
                if (mensagem.get().tipo() == Mensagem.Tipo.SAIR) {
                    break;
                }
                if (mensagem.get().tipo() == Mensagem.Tipo.MSG && !mensagem.get().texto().isBlank()) {
                    enviarATodos(new Mensagem(Mensagem.Tipo.MSG, nome, mensagem.get().texto()));
                }
            }
        } catch (IOException e) {
            // a conexão caiu: o cliente é retirado abaixo
        } finally {
            if (nome != null && conectados.remove(nome) != null) {
                enviarATodos(new Mensagem(Mensagem.Tipo.SAIU, nome, ""));
                enviarListaDeUsuarios();
            }
        }
    }

    private String identificar(BufferedReader entrada, PrintWriter saida) throws IOException {
        String linha;
        while ((linha = entrada.readLine()) != null) {
            var pedido = Protocolo.interpretar(linha, false);
            if (pedido.isEmpty() || pedido.get().tipo() != Mensagem.Tipo.ENTRAR) {
                saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.ERRO, "", "Primeiro envie ENTRAR nome")));
                continue;
            }
            String nome = pedido.get().nome();
            if (!Protocolo.nomeValido(nome)) {
                saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.ERRO, "",
                        "Nome inválido: use de 2 a 15 letras ou números, sem espaços")));
            } else if (conectados.putIfAbsent(nome, saida) != null) {
                saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.ERRO, "", "O nome " + nome + " já está em uso")));
            } else {
                saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.BEMVINDO, nome, "")));
                return nome;
            }
        }
        return null;
    }

    private void enviarATodos(Mensagem m) {
        String linha = Protocolo.linha(m);
        conectados.values().forEach(saida -> saida.println(linha));
    }

    private void enviarListaDeUsuarios() {
        String nomes = String.join(",", new TreeSet<>(conectados.keySet()));
        enviarATodos(new Mensagem(Mensagem.Tipo.USUARIOS, "", nomes));
    }

    static void main() throws IOException {
        ServidorChat chat = new ServidorChat(5000);
        IO.println("Servidor do chat na porta " + chat.getPorta() + ". Para encerrar, clique em Stop.");
        chat.executar();
    }
}
