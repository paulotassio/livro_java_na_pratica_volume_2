/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Gabarito — Questão 1
 */
void main() {
    List<Integer> numeros = List.of(12, 7, 3, 20, 15, 8, 3, 12);

    List<Integer> impares = numeros.stream().filter(n -> n % 2 != 0).distinct().sorted().toList();
    int somaMaioresQue10 = numeros.stream().filter(n -> n > 10).mapToInt(Integer::intValue).sum();
    Optional<Integer> maiorPar = numeros.stream().filter(n -> n % 2 == 0).max(Integer::compare);

    IO.println("Ímpares: " + impares);
    IO.println("Soma dos maiores que 10: " + somaMaioresQue10);
    IO.println("Maior par: " + maiorPar.map(String::valueOf).orElse("não há"));
}
