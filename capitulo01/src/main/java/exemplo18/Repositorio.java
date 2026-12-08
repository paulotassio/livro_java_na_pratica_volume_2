/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.7 — Interfaces genéricas
 * No livro: arquivo Repositorio.java
 */
package exemplo18;

import java.util.List;

public interface Repositorio<T, ID> {

    void salvar(ID id, T objeto);

    T buscar(ID id);

    List<T> listarTodos();

    boolean remover(ID id);
}
