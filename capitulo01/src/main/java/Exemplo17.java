/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.6 — Curingas: ?, extends e super
 */
void resumo(List<?> lista) {
    IO.println(lista.size() + " elemento(s); o primeiro é " + lista.getFirst());
}

void main() {
    resumo(List.of("a", "b"));
    resumo(List.of(3.14, 2.71, 1.41));
}
