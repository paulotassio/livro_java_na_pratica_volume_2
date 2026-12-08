/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 1
 * No livro: arquivo Utilitarios.java
 */
package questao1;

import java.util.List;

public class Utilitarios {

    public static <T extends Comparable<T>> T maior(List<T> lista) {
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("A lista está vazia.");
        }
        T resposta = lista.getFirst();
        for (T item : lista) {
            if (item.compareTo(resposta) > 0) {
                resposta = item;
            }
        }
        return resposta;
    }
}
