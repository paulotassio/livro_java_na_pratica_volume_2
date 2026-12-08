/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 5
 * No livro: arquivo Extremos.java
 */
package questao5;

import java.util.List;

public class Extremos {

    public static Par<Integer, Integer> menorEMaior(List<Integer> numeros) {
        int menor = numeros.getFirst();
        int maior = numeros.getFirst();
        for (int n : numeros) {
            menor = Math.min(menor, n);
            maior = Math.max(maior, n);
        }
        return new Par<>(menor, maior);
    }
}
