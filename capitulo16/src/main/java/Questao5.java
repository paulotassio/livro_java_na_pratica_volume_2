/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 5
 */
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

void main() {
    List<Integer> abertas = new ArrayList<>();
    for (int porta = 4990; porta <= 5010; porta++) {
        try (Socket s = new Socket()) {
            s.connect(new InetSocketAddress("localhost", porta), 200);
            abertas.add(porta);
        } catch (IOException e) {
            // porta fechada ou sem resposta
        }
    }
    IO.println(abertas.isEmpty() ? "Nenhuma porta aberta." : "Portas abertas: " + abertas);
}
