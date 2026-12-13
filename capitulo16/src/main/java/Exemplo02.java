/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.6 — UDP: mensagens sem conexão
 */
import java.net.*;
import java.nio.charset.StandardCharsets;

void main() throws Exception {
    try (DatagramSocket painel = new DatagramSocket(0, InetAddress.getLoopbackAddress());
         DatagramSocket termometro = new DatagramSocket()) {

        for (String leitura : new String[] {"28,5 °C", "29,1 °C", "30,0 °C"}) {
            byte[] dados = leitura.getBytes(StandardCharsets.UTF_8);
            termometro.send(new DatagramPacket(dados, dados.length,
                    InetAddress.getLoopbackAddress(), painel.getLocalPort()));
        }

        byte[] buffer = new byte[512];
        for (int i = 0; i < 3; i++) {
            DatagramPacket pacote = new DatagramPacket(buffer, buffer.length);
            painel.receive(pacote);
            IO.println("Painel recebeu: " + new String(pacote.getData(), 0, pacote.getLength(), StandardCharsets.UTF_8));
        }
    }
}
