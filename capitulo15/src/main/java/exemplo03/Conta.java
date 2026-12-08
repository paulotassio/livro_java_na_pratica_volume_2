/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.2 — synchronized
 * No livro: arquivo Conta.java
 */
package exemplo03;

public class Conta {

    private double saldo;

    public synchronized void depositar(double valor) {
        saldo += valor;
    }

    public synchronized boolean sacar(double valor) {
        if (valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }

    public synchronized double getSaldo() {
        return saldo;
    }
}
