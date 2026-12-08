/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.3 — Um cliente TCP
 */
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

BufferedReader leitor(Socket s) throws IOException {
    return new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
}

PrintWriter escritor(Socket s) throws IOException {
    return new PrintWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true);
}

void main() throws Exception {
    ServerSocket servidor = new ServerSocket(0);
    int porta = servidor.getLocalPort();

    Thread.ofVirtual().start(() -> {
        try (servidor; Socket cliente = servidor.accept();
             BufferedReader entrada = leitor(cliente); PrintWriter saida = escritor(cliente)) {
            saida.println("ECO: " + entrada.readLine().toUpperCase());
        } catch (IOException e) {
            IO.println("Erro no servidor: " + e.getMessage());
        }
    });

    try (Socket socket = new Socket("localhost", porta);
         BufferedReader entrada = leitor(socket); PrintWriter saida = escritor(socket)) {
        saida.println("Olá, servidor!");
        IO.println("Resposta: " + entrada.readLine());
    }
    IO.println("A porta usada foi escolhida pelo sistema? " + (porta > 0));
}
