/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 4
 */
record Oferta(String loja, double preco) {
}

Oferta consultar(String loja) {
    var sorteio = ThreadLocalRandom.current();
    try {
        Thread.sleep(sorteio.nextInt(100, 501));
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
    double preco = switch (loja) {
        case "Loja A" -> 1899.90;
        case "Loja B" -> 1749.00;
        default -> 1815.50;
    };
    return new Oferta(loja, preco);
}

void main() {
    List<String> lojas = List.of("Loja A", "Loja B", "Loja C");
    try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
        List<CompletableFuture<Oferta>> consultas = lojas.stream()
                .map(l -> CompletableFuture.supplyAsync(() -> consultar(l), executor))
                .toList();

        Object primeira = CompletableFuture.anyOf(consultas.toArray(new CompletableFuture[0])).join();
        IO.println("Primeira resposta veio de uma das lojas? " + (primeira instanceof Oferta));

        CompletableFuture.allOf(consultas.toArray(new CompletableFuture[0])).join();
        Oferta melhor = consultas.stream()
                .map(CompletableFuture::join)
                .min(Comparator.comparingDouble(Oferta::preco))
                .orElseThrow();
        IO.println("Menor preço: " + melhor.loja() + ", R$ %,.2f".formatted(melhor.preco()));
    }
}
