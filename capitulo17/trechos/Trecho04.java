/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.7 — Bibliotecas de JSON
 * Trecho citado no texto do livro: não é um programa completo.
 */
EnderecoViaCep e = new Gson().fromJson(resposta.body(), EnderecoViaCep.class);
