/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.7 — Interfaces genéricas
 * No livro: arquivo RepositorioEmMemoria.java
 */
package exemplo18;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioEmMemoria<T, ID> implements Repositorio<T, ID> {

    private final Map<ID, T> dados = new LinkedHashMap<>();

    @Override
    public void salvar(ID id, T objeto) {
        dados.put(id, objeto);
    }

    @Override
    public T buscar(ID id) {
        return dados.get(id);
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public boolean remover(ID id) {
        return dados.remove(id) != null;
    }
}
