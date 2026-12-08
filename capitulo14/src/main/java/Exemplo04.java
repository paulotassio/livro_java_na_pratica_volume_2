/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.3 — Os estados de uma thread
 */
void main() throws InterruptedException {
    Thread t = new Thread(() -> {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            IO.println("interrompida");
        }
    });
    IO.println("Antes do start: " + t.getState());
    t.start();
    Thread.sleep(100);
    IO.println("Dormindo: " + t.getState());
    t.join();
    IO.println("Depois do join: " + t.getState());
}
