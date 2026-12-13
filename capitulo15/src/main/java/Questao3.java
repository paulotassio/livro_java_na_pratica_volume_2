/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 3
 */
void main() throws Exception {
    long n = 1_000_000;
    int partes = 10;
    long tamanho = n / partes;
    List<Callable<Long>> tarefas = new ArrayList<>();
    for (int p = 0; p < partes; p++) {
        long inicio = p * tamanho + 1;
        long fim = (p + 1) * tamanho;
        tarefas.add(() -> {
            long soma = 0;
            for (long i = inicio; i <= fim; i++) {
                soma += i * i;
            }
            return soma;
        });
    }

    long total = 0;
    try (ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())) {
        for (Future<Long> f : executor.invokeAll(tarefas)) {
            total += f.get();
        }
    }
    long formula = n * (n + 1) * (2 * n + 1) / 6;
    IO.println("Soma dos quadrados: " + total);
    IO.println("Confere com a fórmula? " + (total == formula));
}
