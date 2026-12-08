/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.4 — Lendo anotações: um validador
 * No livro: arquivo Principal.java
 */
package exemplo04;

import java.util.List;

public class Principal {

    void main() {
        List<Object> objetos = List.of(
                new Aluno("Ana", "2026001", 17, null),
                new Aluno("  ", null, 3, "transferido"),
                new Produto("Caderno", 1500));

        for (Object o : objetos) {
            List<String> erros = Validador.validar(o);
            String tipo = o.getClass().getSimpleName();
            if (erros.isEmpty()) {
                IO.println(tipo + ": válido");
            } else {
                IO.println(tipo + ": " + erros.size() + " erro(s)");
                erros.forEach(e -> IO.println("  - " + e));
            }
        }
    }
}
