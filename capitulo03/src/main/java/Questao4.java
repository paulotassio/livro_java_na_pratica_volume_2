/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Gabarito — Questão 4
 */
void main() {
    List<String> nomes = new ArrayList<>(List.of("  ana ", "BRUNO", "carla  ", "", "Davi"));
    nomes.removeIf(String::isBlank);
    nomes.replaceAll(String::strip);
    nomes.replaceAll(n -> n.substring(0, 1).toUpperCase() + n.substring(1).toLowerCase());
    nomes.forEach(IO::println);
}
