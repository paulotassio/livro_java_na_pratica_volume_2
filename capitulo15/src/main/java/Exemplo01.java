/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.1 — Condição de corrida
 */
volatile int contador = 0;

void main() throws InterruptedException {
    Runnable tarefa = () -> {
        for (int i = 0; i < 10_000_000; i++) {
            contador++;
        }
    };
    Thread t1 = new Thread(tarefa);
    Thread t2 = new Thread(tarefa);
    t1.start();
    t2.start();
    t1.join();
    t2.join();
    IO.println("Esperado: 20000000");
    IO.println("Perdeu incrementos? " + (contador < 20_000_000));
}
