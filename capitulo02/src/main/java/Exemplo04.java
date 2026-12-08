/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
void main() {
    List<String> palavras = List.of("uva", "maçã", "banana", "uva", "abacaxi", "maçã");
    IO.println("HashSet:       " + new HashSet<>(palavras));
    IO.println("LinkedHashSet: " + new LinkedHashSet<>(palavras));
    IO.println("TreeSet:       " + new TreeSet<>(palavras));
}
