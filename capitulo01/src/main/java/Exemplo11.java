/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.5 — Tipos limitados: extends
 */
<T extends Comparable<T>> T maior(List<T> lista) {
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
    IO.println(maior(List.of("pera", "abacaxi", "uva", "manga")));
    IO.println(maior(List.of(LocalDate.of(2025, 12, 25), LocalDate.of(2026, 3, 1))));
}
