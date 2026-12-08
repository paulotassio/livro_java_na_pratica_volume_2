/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.5 — Testando o servidor com clientes de verdade
 * No livro: arquivo TesteDoChat.java
 */
package exemplo01;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class TesteDoChat {

    static String proxima(BlockingQueue<Mensagem> fila) throws InterruptedException {
        Mensagem m = fila.poll(2, TimeUnit.SECONDS);
        return m == null ? "(nada)" : Protocolo.linha(m);
    }

    void main() throws Exception {
        ServidorChat servidor = new ServidorChat(0);
        Thread.ofVirtual().start(servidor::executar);
        int porta = servidor.getPorta();

        BlockingQueue<Mensagem> daAna = new LinkedBlockingQueue<>();
        BlockingQueue<Mensagem> doBruno = new LinkedBlockingQueue<>();
        BlockingQueue<Mensagem> doIntruso = new LinkedBlockingQueue<>();

        try (ClienteChat ana = new ClienteChat(); ClienteChat bruno = new ClienteChat();
             ClienteChat intruso = new ClienteChat()) {
            ana.conectar("localhost", porta, "Ana", daAna::add);
            IO.println("Ana recebeu: " + proxima(daAna) + " | " + proxima(daAna) + " | " + proxima(daAna));

            bruno.conectar("localhost", porta, "Bruno", doBruno::add);
            IO.println("Bruno recebeu: " + proxima(doBruno) + " | " + proxima(doBruno) + " | " + proxima(doBruno));
            IO.println("Ana recebeu: " + proxima(daAna) + " | " + proxima(daAna));

            intruso.conectar("localhost", porta, "Ana", doIntruso::add);
            IO.println("O segundo Ana recebeu: " + proxima(doIntruso));

            ana.enviar("Olá, Bruno! Tudo certo?");
            IO.println("Bruno recebeu: " + proxima(doBruno));
            IO.println("Ana recebeu: " + proxima(daAna));
        }
        servidor.parar();
    }
}
