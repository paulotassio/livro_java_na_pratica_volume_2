/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {

    void main() throws InterruptedException {
        Estacionamento estacionamento = new Estacionamento(10);
        AtomicInteger entraram = new AtomicInteger();
        List<Thread> carros = new ArrayList<>();
        for (int i = 1; i <= 30; i++) {
            String placa = "CAR-%04d".formatted(i);
            carros.add(Thread.ofVirtual().start(() -> {
                if (estacionamento.entrar(placa)) {
                    entraram.incrementAndGet();
                }
            }));
        }
        for (Thread t : carros) {
            t.join();
        }
        IO.println("Carros que conseguiram vaga: " + entraram.get());
        IO.println("Máximo de carros ao mesmo tempo: " + estacionamento.getMaximoOcupado());
    }
}
