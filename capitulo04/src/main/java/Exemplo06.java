/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.4 — Operações terminais
 */
void main() {
    List<Integer> numeros = List.of(3, 5, 2, 8);
    int soma = numeros.stream().reduce(0, Integer::sum);
    int produto = numeros.stream().reduce(1, (a, b) -> a * b);
    String frase = Stream.of("Java", "na", "prática").reduce("", (a, b) -> a + b + " ").strip();
    IO.println(soma + " " + produto + " [" + frase + "]");
}
