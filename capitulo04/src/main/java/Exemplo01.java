/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.1 — O que é um stream
 */
void main() {
    List<String> nomes = List.of("Bruno", "ana", "Carla", "davi", "Elaine", "fábio");

    List<String> resultado = nomes.stream()
            .filter(n -> n.length() <= 5)
            .map(String::toUpperCase)
            .sorted()
            .toList();

    IO.println(resultado);
    IO.println("Lista original: " + nomes);
}
