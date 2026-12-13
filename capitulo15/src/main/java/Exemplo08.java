/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.5 — CompletableFuture: encadeando tarefas
 */
String consultar(String o, String resposta, int ms) {
    try {
        Thread.sleep(ms);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
    return resposta;
}

void main() {
    long inicio = System.currentTimeMillis();
    try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
        var cliente = CompletableFuture.supplyAsync(() -> consultar("cliente", "Ana Souza", 300), executor);
        var promocoes = CompletableFuture.supplyAsync(() -> consultar("promoções", "café 20% off", 400), executor);
        var frete = CompletableFuture.supplyAsync(() -> consultar("frete", "12.50", 200), executor)
                .thenApply(Double::parseDouble)
                .thenApply(valor -> valor > 10 ? valor : 0.0);

        var saudacao = cliente.thenApply(nome -> "Olá, " + nome.split(" ")[0] + "!");
        var pagina = saudacao.thenCombine(promocoes, (s, p) -> s + " Hoje: " + p + ".")
                .thenCombine(frete, (texto, f) -> texto + " Frete: R$ %.2f.".formatted(f));

        IO.println(pagina.join());
    }
    long ms = System.currentTimeMillis() - inicio;
    IO.println("Levou menos de 600 ms? " + (ms < 600));

    var falha = CompletableFuture.supplyAsync(() -> Integer.parseInt("doze"))
            .thenApply(n -> n * 2)
            .exceptionally(erro -> -1);
    IO.println("Com falha: " + falha.join());
}
