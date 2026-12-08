/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.1 — Processos e threads
 */
void main() {
    Thread atual = Thread.currentThread();
    IO.println("Thread: " + atual.getName());
    IO.println("Núcleos disponíveis: " + (Runtime.getRuntime().availableProcessors() > 0));
}
