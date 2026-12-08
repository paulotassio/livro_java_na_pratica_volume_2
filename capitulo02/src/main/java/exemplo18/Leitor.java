/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.7 — Coleções nos relacionamentos entre objetos
 * No livro: arquivo Leitor.java
 */
package exemplo18;

import java.util.LinkedHashSet;
import java.util.Set;

public class Leitor {

    private final String nome;
    private final Set<Livro> emprestados = new LinkedHashSet<>();

    public Leitor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public Set<Livro> getEmprestados() {
        return Set.copyOf(emprestados);
    }

    void receber(Livro livro) {
        emprestados.add(livro);
    }

    void devolver(Livro livro) {
        emprestados.remove(livro);
    }

    @Override
    public String toString() {
        return nome;
    }
}
