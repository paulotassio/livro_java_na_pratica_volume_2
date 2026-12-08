/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.2 — Criando threads
 */
void main() {
    Runnable tarefa = () -> IO.println("Executando na thread " + Thread.currentThread().getName());
    new Thread(tarefa, "auxiliar").run();
    new Thread(tarefa, "auxiliar").start();
}
