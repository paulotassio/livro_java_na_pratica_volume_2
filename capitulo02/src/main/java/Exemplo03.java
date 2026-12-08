/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
void main() {
    Set<String> visitantes = new HashSet<>();
    IO.println(visitantes.add("Ana"));
    IO.println(visitantes.add("Bruno"));
    IO.println(visitantes.add("Ana"));
    IO.println("Visitantes únicos: " + visitantes.size());
    IO.println("A Carla veio? " + visitantes.contains("Carla"));
}
