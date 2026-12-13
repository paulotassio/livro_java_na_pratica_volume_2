/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.2 — Um servidor TCP
 */
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

void main() throws IOException {
    try (ServerSocket servidor = new ServerSocket(5000)) {
        IO.println("Servidor esperando conexões na porta 5000...");
        while (true) {
            try (Socket cliente = servidor.accept();
                 BufferedReader entrada = new BufferedReader(
                         new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter saida = new PrintWriter(
                         new OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

                IO.println("Cliente conectado: " + cliente.getInetAddress().getHostAddress());
                String linha = entrada.readLine();
                saida.println("ECO: " + linha.toUpperCase());
            }
        }
    }
}
