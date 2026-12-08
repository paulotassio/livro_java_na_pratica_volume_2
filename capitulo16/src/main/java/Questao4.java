/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 4
 */
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

void main() throws Exception {
    AtomicInteger visitas = new AtomicInteger();
    ServerSocket servidor = new ServerSocket(0);
    Thread.ofVirtual().start(() -> {
        try (servidor; var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            while (true) {
                Socket cliente = servidor.accept();
                executor.submit(() -> {
                    try (cliente; PrintWriter saida = new PrintWriter(new OutputStreamWriter(
                            cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {
                        saida.println("Você é o visitante número " + visitas.incrementAndGet());
                    } catch (IOException e) {
                        IO.println("Erro: " + e.getMessage());
                    }
                });
            }
        } catch (IOException e) {
            // o servidor foi fechado: fim do programa
        }
    });

    Set<Integer> numeros = ConcurrentHashMap.newKeySet();
    List<Thread> clientes = new ArrayList<>();
    for (int i = 0; i < 100; i++) {
        clientes.add(Thread.ofVirtual().start(() -> {
            try (Socket s = new Socket("localhost", servidor.getLocalPort());
                 BufferedReader entrada = new BufferedReader(
                         new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8))) {
                String resposta = entrada.readLine();
                numeros.add(Integer.parseInt(resposta.substring(resposta.lastIndexOf(' ') + 1)));
            } catch (IOException e) {
                IO.println("Cliente falhou: " + e.getMessage());
            }
        }));
    }
    for (Thread t : clientes) {
        t.join();
    }
    servidor.close();

    IO.println("Respostas diferentes: " + numeros.size());
    IO.println("De 1 a 100, sem faltas? " + numeros.equals(IntStream.rangeClosed(1, 100).boxed().collect(Collectors.toSet())));
}
