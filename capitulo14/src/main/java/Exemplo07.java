/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.6 — Threads virtuais
 */
void main() throws InterruptedException {
    int quantidade = 10_000;
    long inicio = System.currentTimeMillis();

    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < quantidade; i++) {
        threads.add(Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }));
    }
    for (Thread t : threads) {
        t.join();
    }

    double segundos = (System.currentTimeMillis() - inicio) / 1000.0;
    IO.println(quantidade + " tarefas de 1 segundo concluídas.");
    IO.println("Levou menos de 3 segundos? " + (segundos < 3));
    IO.println("As threads são virtuais? " + threads.getFirst().isVirtual());
}
