/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
synchronized (historico) {
    historico.forEach(saida::println);
}
