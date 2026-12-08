/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.5 — Gravando, buscando, alterando e excluindo
 * Trecho citado no texto do livro: não é um programa completo.
 */
Aluno doFormulario = ...;            // objeto alterado fora de uma transação
fabrica.runInTransaction(em -> em.merge(doFormulario));
