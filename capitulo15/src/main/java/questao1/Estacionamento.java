/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 1
 * No livro: arquivo Estacionamento.java
 */
package questao1;

import java.util.HashSet;
import java.util.Set;

public class Estacionamento {

    private final int vagas;
    private final Set<String> carros = new HashSet<>();
    private int maximoOcupado;

    public Estacionamento(int vagas) {
        this.vagas = vagas;
    }

    public synchronized boolean entrar(String placa) {
        if (carros.size() >= vagas) {
            return false;
        }
        carros.add(placa);
        maximoOcupado = Math.max(maximoOcupado, carros.size());
        return true;
    }

    public synchronized void sair(String placa) {
        carros.remove(placa);
    }

    public synchronized int getMaximoOcupado() {
        return maximoOcupado;
    }
}
