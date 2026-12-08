/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.7 — Coleções nos relacionamentos entre objetos
 * No livro: arquivo Biblioteca.java
 */
package exemplo18;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class Biblioteca {

    private final Map<String, Livro> acervo = new TreeMap<>();
    private final Map<Livro, Leitor> comQuem = new HashMap<>();
    private final Map<Livro, Queue<Leitor>> esperas = new HashMap<>();

    public void cadastrar(Livro livro) {
        acervo.put(livro.codigo(), livro);
    }

    public void emprestar(String codigo, Leitor leitor) {
        Livro livro = acervo.get(codigo);
        if (livro == null) {
            IO.println("Livro " + codigo + " não existe.");
        } else if (comQuem.containsKey(livro)) {
            esperas.computeIfAbsent(livro, l -> new ArrayDeque<>()).offer(leitor);
            IO.println(leitor + " entrou na fila de “" + livro.titulo() + "”.");
        } else {
            comQuem.put(livro, leitor);
            leitor.receber(livro);
            IO.println(leitor + " pegou “" + livro.titulo() + "”.");
        }
    }

    public void devolver(String codigo) {
        Livro livro = acervo.get(codigo);
        Leitor leitor = comQuem.remove(livro);
        leitor.devolver(livro);
        IO.println(leitor + " devolveu “" + livro.titulo() + "”.");
        Queue<Leitor> fila = esperas.get(livro);
        if (fila != null && !fila.isEmpty()) {
            emprestar(codigo, fila.poll());
        }
    }

    public void relatorio() {
        for (Livro livro : acervo.values()) {
            Leitor leitor = comQuem.get(livro);
            String situacao = leitor == null ? "disponível" : "com " + leitor;
            IO.println(livro.codigo() + " " + livro.titulo() + ": " + situacao);
        }
    }
}
