/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.3 — Variáveis atômicas e coleções concorrentes
 */
void main() throws InterruptedException {
    AtomicInteger contador = new AtomicInteger();
    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < 4; i++) {
        threads.add(Thread.ofPlatform().start(() -> {
            for (int j = 0; j < 500_000; j++) {
                contador.incrementAndGet();
            }
        }));
    }
    for (Thread t : threads) {
        t.join();
    }
    IO.println("Contador: " + contador.get());
    IO.println("Somando 10: " + contador.addAndGet(10));
    IO.println("Trocou 42 por 0? " + contador.compareAndSet(42, 0));
}
