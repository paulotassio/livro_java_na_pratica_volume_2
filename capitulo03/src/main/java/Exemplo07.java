/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.5 — Lambdas nas coleções
 */
void main() {
    List<String> nomes = new ArrayList<>(List.of("ana", "Bruno", "", "carla", "  ", "davi"));

    nomes.removeIf(String::isBlank);
    IO.println("Sem vazios: " + nomes);

    nomes.replaceAll(n -> n.substring(0, 1).toUpperCase() + n.substring(1));
    IO.println("Padronizados: " + nomes);

    nomes.sort(Comparator.comparing(String::length).thenComparing(Comparator.reverseOrder()));
    IO.println("Por tamanho: " + nomes);

    nomes.forEach(n -> IO.println("- " + n));
}
