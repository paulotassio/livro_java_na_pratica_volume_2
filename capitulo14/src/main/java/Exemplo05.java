/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.4 — Interrompendo uma thread
 */
void main() throws InterruptedException {
    Thread relogio = new Thread(() -> {
        int segundos = 0;
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                IO.println("Pedido de parada recebido.");
                break;
            }
            segundos++;
            IO.println("Tique " + segundos);
        }
        IO.println("O relógio parou de forma organizada.");
    });
    relogio.start();
    Thread.sleep(350);
    relogio.interrupt();
    relogio.join();
}
