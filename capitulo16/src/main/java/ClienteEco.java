/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.3 — Um cliente TCP
 */
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

void main() throws IOException {
    String mensagem = IO.readln("Mensagem: ");
    try (Socket socket = new Socket("localhost", 5000);
         BufferedReader entrada = new BufferedReader(
                 new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
         PrintWriter saida = new PrintWriter(
                 new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

        saida.println(mensagem);
        IO.println("Resposta: " + entrada.readLine());
    } catch (ConnectException e) {
        IO.println("Não foi possível conectar. O servidor está rodando?");
    }
}
