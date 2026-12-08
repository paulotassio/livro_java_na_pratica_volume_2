/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.4 — Executores: pensando em tarefas
 */
int contarPrimos(int inicio, int fim) {
    int total = 0;
    for (int n = Math.max(inicio, 2); n < fim; n++) {
        boolean primo = true;
        for (int d = 2; d * d <= n && primo; d++) {
            primo = n % d != 0;
        }
        if (primo) {
            total++;
        }
    }
    return total;
}

void main() throws Exception {
    int processadores = Runtime.getRuntime().availableProcessors();
    try (ExecutorService executor = Executors.newFixedThreadPool(processadores)) {
        List<Future<Integer>> partes = new ArrayList<>();
        int tamanho = 100_000;
        for (int inicio = 0; inicio < 2_000_000; inicio += tamanho) {
            int a = inicio;
            partes.add(executor.submit(() -> contarPrimos(a, a + tamanho)));
        }
        int total = 0;
        for (Future<Integer> f : partes) {
            total += f.get();
        }
        IO.println(partes.size() + " tarefas executadas por um grupo de threads.");
        IO.println("Total de primos até 2000000: " + total);
    }
}
