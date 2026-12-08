/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 3
 */
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

void main() {
    try (Socket socket = new Socket("localhost", 5000);
         BufferedReader entrada = new BufferedReader(
                 new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
         PrintWriter saida = new PrintWriter(
                 new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

        IO.println(entrada.readLine());
        while (true) {
            String comando = IO.readln("> ");
            saida.println(comando);
            String resposta = entrada.readLine();
            if (resposta == null) {
                IO.println("O servidor encerrou a conexão.");
                break;
            }
            IO.println(resposta);
            if (comando.strip().equalsIgnoreCase("SAIR")) {
                break;
            }
        }
    } catch (ConnectException e) {
        IO.println("Não foi possível conectar. O servidor está rodando?");
    } catch (IOException e) {
        IO.println("Erro de comunicação: " + e.getMessage());
    }
}
