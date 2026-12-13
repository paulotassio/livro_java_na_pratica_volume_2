/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.2 — synchronized
 */
int contador = 0;
final Object trava = new Object();

void main() throws InterruptedException {
    Runnable tarefa = () -> {
        for (int i = 0; i < 1_000_000; i++) {
            synchronized (trava) {
                contador++;
            }
        }
    };
    Thread t1 = new Thread(tarefa);
    Thread t2 = new Thread(tarefa);
    t1.start();
    t2.start();
    t1.join();
    t2.join();
    IO.println("Contador: " + contador);
}
