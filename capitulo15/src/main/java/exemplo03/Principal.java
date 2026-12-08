/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.2 — synchronized
 * No livro: arquivo Principal.java
 */
package exemplo03;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    void main() throws InterruptedException {
        Conta conta = new Conta();
        conta.depositar(1000);
        int[] saquesFeitos = new int[1];
        List<Thread> clientes = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            clientes.add(Thread.ofVirtual().start(() -> {
                if (conta.sacar(100)) {
                    synchronized (saquesFeitos) {
                        saquesFeitos[0]++;
                    }
                }
            }));
        }
        for (Thread t : clientes) {
            t.join();
        }
        IO.println("Saques feitos: " + saquesFeitos[0] + "; saldo final: " + conta.getSaldo());
    }
}
