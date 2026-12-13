/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.6 — Threads virtuais
 * Trecho citado no texto do livro: não é um programa completo.
 */
Thread t1 = Thread.ofVirtual().start(() -> tarefa());
Thread t2 = Thread.startVirtualThread(() -> tarefa());
