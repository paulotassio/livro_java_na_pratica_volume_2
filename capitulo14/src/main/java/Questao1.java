/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Gabarito — Questão 1
 */
void main() throws InterruptedException {
    String[] nomes = {"A", "B", "C"};
    int[] pausas = {100, 150, 250};
    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < nomes.length; i++) {
        int pausa = pausas[i];
        Thread t = new Thread(() -> {
            for (int n = 1; n <= 3; n++) {
                IO.println(Thread.currentThread().getName() + " " + n);
                try {
                    Thread.sleep(pausa);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }, nomes[i]);
        threads.add(t);
        t.start();
    }
    for (Thread t : threads) {
        t.join();
    }
    IO.println("Todas terminaram");
}
