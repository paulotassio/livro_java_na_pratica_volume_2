/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Gabarito — Questão 4
 */
void main() throws InterruptedException {
    int arquivos = 50;
    boolean[] baixado = new boolean[arquivos];
    int[] tempos = new int[arquivos];
    long inicio = System.currentTimeMillis();

    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < arquivos; i++) {
        int n = i;
        tempos[n] = ThreadLocalRandom.current().nextInt(200, 801);
        threads.add(Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(tempos[n]);
                baixado[n] = true;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }));
    }
    for (Thread t : threads) {
        t.join();
    }

    long total = System.currentTimeMillis() - inicio;
    long soma = Arrays.stream(tempos).sum();
    boolean todos = IntStream.range(0, arquivos).allMatch(i -> baixado[i]);
    IO.println("Todos os " + arquivos + " arquivos baixados? " + todos);
    IO.println("Tempo total menor que 1,5 segundo? " + (total < 1500));
    IO.println("Soma dos tempos individuais maior que 10 segundos? " + (soma > 10_000));
}
