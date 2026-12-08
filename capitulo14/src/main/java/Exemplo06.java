/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.5 — Dividindo o trabalho entre threads
 */
boolean primo(int n) {
    if (n < 2) {
        return false;
    }
    for (int d = 2; (long) d * d <= n; d++) {
        if (n % d == 0) {
            return false;
        }
    }
    return true;
}

int contarPrimos(int inicio, int fim) {
    int total = 0;
    for (int n = inicio; n < fim; n++) {
        if (primo(n)) {
            total++;
        }
    }
    return total;
}

void main() throws InterruptedException {
    int limite = 2_000_000;
    int partes = 4;
    int[] resultados = new int[partes];
    Thread[] threads = new Thread[partes];

    for (int i = 0; i < partes; i++) {
        int parte = i;
        int inicio = limite / partes * parte;
        int fim = limite / partes * (parte + 1);
        threads[i] = new Thread(() -> resultados[parte] = contarPrimos(inicio, fim));
        threads[i].start();
    }
    for (Thread t : threads) {
        t.join();
    }

    IO.println("Primos em cada parte: " + Arrays.toString(resultados));
    IO.println("Total de primos até " + limite + ": " + Arrays.stream(resultados).sum());
}
