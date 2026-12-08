/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.2 — Criando streams
 */
void main() {
    IO.println(List.of(3, 1, 2).stream().toList());
    IO.println(Stream.of("a", "b", "c").toList());
    IO.println(Arrays.stream(new int[] {5, 10, 15}).sum());
    IO.println(IntStream.rangeClosed(1, 5).boxed().toList());
    IO.println(Stream.iterate(1, n -> n * 2).limit(10).toList());
    IO.println("banana".chars().filter(c -> c == 'a').count());
}
