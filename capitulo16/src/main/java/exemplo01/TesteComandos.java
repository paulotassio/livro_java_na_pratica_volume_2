/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.4 — Atendendo vários clientes ao mesmo tempo
 * No livro: arquivo TesteComandos.java
 */
package exemplo01;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class TesteComandos {

    static List<String> conversar(int porta, List<String> comandos) throws Exception {
        List<String> respostas = new ArrayList<>();
        try (Socket socket = new Socket("localhost", porta);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter saida = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {
            entrada.readLine();
            for (String c : comandos) {
                saida.println(c);
                respostas.add(c + " → " + entrada.readLine());
            }
        }
        return respostas;
    }

    void main() throws Exception {
        ServidorDeComandos servidor = new ServidorDeComandos(0);
        Thread.ofVirtual().start(servidor::executar);

        Map<String, List<String>> conversas = new ConcurrentHashMap<>();
        Map<String, List<String>> roteiros = Map.of(
                "Ana", List.of("SOMA 2 3", "MAIUSCULAS ação", "SAIR"),
                "Bruno", List.of("SOMA 1,5 2", "DANÇAR", "SAIR"),
                "Carla", List.of("maiusculas olá", "SAIR"));
        List<Thread> clientes = new ArrayList<>();
        roteiros.forEach((nome, comandos) -> clientes.add(Thread.ofVirtual().start(() -> {
            try {
                conversas.put(nome, conversar(servidor.getPorta(), comandos));
            } catch (Exception e) {
                conversas.put(nome, List.of("falhou: " + e.getMessage()));
            }
        })));
        for (Thread t : clientes) {
            t.join();
        }
        servidor.parar();

        new TreeMap<>(conversas).forEach((nome, respostas) -> {
            IO.println(nome + ":");
            respostas.forEach(r -> IO.println("  " + r));
        });
    }
}
