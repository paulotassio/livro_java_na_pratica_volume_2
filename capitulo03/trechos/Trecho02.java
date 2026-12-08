/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.1 — Passando comportamento como parâmetro
 * Trecho citado no texto do livro: não é um programa completo.
 */
IO.println(filtrar(produtos, p -> p.categoria().equals("limpeza")));
IO.println(filtrar(produtos, p -> p.nome().startsWith("A")));
