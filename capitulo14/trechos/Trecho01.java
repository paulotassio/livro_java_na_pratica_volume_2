/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.2 — Criando threads
 * Trecho citado no texto do livro: não é um programa completo.
 */
Thread t = Thread.ofPlatform().name("relatorio").daemon(true).start(() -> gerarRelatorio());
