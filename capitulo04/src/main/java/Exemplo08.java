/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.5 — Streams numéricos
 */
void main() {
    int somaDosQuadrados = IntStream.rangeClosed(1, 10).map(n -> n * n).sum();
    IO.println("Soma dos quadrados de 1 a 10: " + somaDosQuadrados);

    String tabuada = IntStream.rangeClosed(1, 5)
            .mapToObj(i -> "7 x " + i + " = " + 7 * i)
            .collect(Collectors.joining("; "));
    IO.println(tabuada);
}
