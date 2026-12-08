/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Gabarito — Questão 1
 */
void main() {
    Comparator<String> porTamanho = (a, b) -> Integer.compare(a.length(), b.length());
    List<String> frutas = new ArrayList<>(List.of("banana", "kiwi", "abacaxi", "uva"));
    frutas.sort(porTamanho);
    IO.println(frutas);
}
