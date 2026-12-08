/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Gabarito — Questão 3
 * Trecho citado no texto do livro: não é um programa completo.
 */
int contarComThreads(int limite, int partes) throws InterruptedException {
    int[] resultados = new int[partes];
    Thread[] threads = new Thread[partes];
    for (int i = 0; i < partes; i++) {
        int parte = i;
        int inicio = limite / partes * parte;
        int fim = parte == partes - 1 ? limite : limite / partes * (parte + 1);
        threads[i] = new Thread(() -> resultados[parte] = contarPrimos(inicio, fim));
        threads[i].start();
    }
    for (Thread t : threads) {
        t.join();
    }
    return Arrays.stream(resultados).sum();
}

void main() throws InterruptedException {
    for (int partes : new int[] {1, 2, 4, 8}) {
        long t0 = System.nanoTime();
        int total = contarComThreads(2_000_000, partes);
        IO.println("%d parte(s): %d primos em %d ms".formatted(partes, total, (System.nanoTime() - t0) / 1_000_000));
    }
}
