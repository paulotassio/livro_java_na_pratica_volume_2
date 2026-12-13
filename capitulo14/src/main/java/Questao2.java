/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Gabarito — Questão 2
 */
void main() throws InterruptedException {
    long inicio = System.currentTimeMillis();
    Thread cronometro = new Thread(() -> {
        int segundos = 0;
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
            segundos++;
            IO.println("Segundos: " + segundos);
        }
    });
    cronometro.start();
    IO.readln("Tecle Enter para parar.\n");
    cronometro.interrupt();
    cronometro.join();
    IO.println("Tempo total: %.1f segundos".formatted((System.currentTimeMillis() - inicio) / 1000.0));
}
