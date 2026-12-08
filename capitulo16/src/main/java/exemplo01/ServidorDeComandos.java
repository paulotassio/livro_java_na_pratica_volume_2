/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.4 — Atendendo vários clientes ao mesmo tempo
 * No livro: arquivo ServidorDeComandos.java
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
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ServidorDeComandos {

    private final ServerSocket servidor;
    private final AtomicInteger atendidos = new AtomicInteger();

    public ServidorDeComandos(int porta) throws IOException {
        servidor = new ServerSocket(porta);
    }

    public int getPorta() {
        return servidor.getLocalPort();
    }

    public void executar() {
        try (servidor; ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            while (!servidor.isClosed()) {
                Socket cliente = servidor.accept();
                executor.submit(() -> atender(cliente));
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

    private void atender(Socket cliente) {
        int numero = atendidos.incrementAndGet();
        try (cliente;
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter saida = new PrintWriter(
                     new OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

            saida.println("BEM-VINDO cliente " + numero);
            String linha;
            while ((linha = entrada.readLine()) != null) {
                String resposta = responder(linha.strip());
                saida.println(resposta);
                if (resposta.equals("ATÉ LOGO")) {
                    break;
                }
            }
        } catch (IOException e) {
            IO.println("Cliente " + numero + " desconectou com erro: " + e.getMessage());
        }
    }

    static String responder(String comando) {
        String[] partes = comando.split(" ", 2);
        return switch (partes[0].toUpperCase()) {
            case "HORA" -> LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
            case "SOMA" -> somar(partes.length > 1 ? partes[1] : "");
            case "MAIUSCULAS" -> partes.length > 1 ? partes[1].toUpperCase() : "";
            case "SAIR" -> "ATÉ LOGO";
            default -> "ERRO comando desconhecido";
        };
    }

    private static String somar(String argumentos) {
        try {
            String[] n = argumentos.split(" ");
            return String.valueOf(Double.parseDouble(n[0]) + Double.parseDouble(n[1]));
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            return "ERRO use SOMA a b";
        }
    }

    static void main() throws IOException {
        ServidorDeComandos s = new ServidorDeComandos(5000);
        IO.println("Servidor de comandos na porta " + s.getPorta());
        s.executar();
    }
}
