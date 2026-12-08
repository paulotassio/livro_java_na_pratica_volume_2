/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 4
 * No livro: arquivo Biblioteca.java
 */
package questao4;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.TreeMap;

public class Biblioteca {

    private final Map<String, Livro> acervo = new TreeMap<>();
    private final Map<Livro, Leitor> comQuem = new HashMap<>();
    private final Map<Livro, Queue<Leitor>> esperas = new HashMap<>();

    public void cadastrar(Livro livro) {
        acervo.put(livro.codigo(), livro);
    }

    public Resultado emprestar(String codigo, Leitor leitor) {
        Livro livro = acervo.get(codigo);
        if (livro == null) {
            return Resultado.LIVRO_INEXISTENTE;
        }
        if (comQuem.containsKey(livro)) {
            esperas.computeIfAbsent(livro, l -> new ArrayDeque<>()).offer(leitor);
            return Resultado.NA_FILA;
        }
        comQuem.put(livro, leitor);
        return Resultado.EMPRESTADO;
    }

    public void devolver(String codigo) {
        Livro livro = acervo.get(codigo);
        comQuem.remove(livro);
        Queue<Leitor> fila = esperas.get(livro);
        if (fila != null && !fila.isEmpty()) {
            emprestar(codigo, fila.poll());
        }
    }

    public Optional<Leitor> comQuem(String codigo) {
        Livro livro = acervo.get(codigo);
        return livro == null ? Optional.empty() : Optional.ofNullable(comQuem.get(livro));
    }
}
