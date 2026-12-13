/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 2
 */
void main() throws InterruptedException {
    Semaphore vagas = new Semaphore(10);
    AtomicInteger estacionados = new AtomicInteger();
    AtomicInteger maximo = new AtomicInteger();
    AtomicInteger atendidos = new AtomicInteger();

    try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
        for (int i = 0; i < 30; i++) {
            executor.submit(() -> {
                vagas.acquire();
                try {
                    int agora = estacionados.incrementAndGet();
                    maximo.accumulateAndGet(agora, Math::max);
                    Thread.sleep(100);
                    atendidos.incrementAndGet();
                } finally {
                    estacionados.decrementAndGet();
                    vagas.release();
                }
                return null;
            });
        }
    }
    IO.println("Carros atendidos: " + atendidos.get());
    IO.println("Máximo ao mesmo tempo: " + maximo.get());
}
