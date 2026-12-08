/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.5 — Tipos limitados: extends
 */
<T> T maior(List<T> lista) {
    T resposta = lista.getFirst();
    for (T item : lista) {
        if (item.compareTo(resposta) > 0) {
            resposta = item;
        }
    }
    return resposta;
}

void main() {
    IO.println(maior(List.of(3, 8, 5)));
}
