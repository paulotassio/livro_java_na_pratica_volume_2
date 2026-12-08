/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.3 — Operações intermediárias
 */
record Pedido(String cliente, List<String> itens) {
}

void main() {
    List<Pedido> pedidos = List.of(
            new Pedido("Ana", List.of("café", "açúcar")),
            new Pedido("Bruno", List.of("pão", "café", "leite")),
            new Pedido("Carla", List.of("leite")));

    List<String> todosOsItens = pedidos.stream()
            .flatMap(p -> p.itens().stream())
            .distinct()
            .toList();
    IO.println(todosOsItens);

    List<String> palavras = Stream.of("o sol nasce", "a lua brilha")
            .flatMap(frase -> Arrays.stream(frase.split(" ")))
            .toList();
    IO.println(palavras);
}
