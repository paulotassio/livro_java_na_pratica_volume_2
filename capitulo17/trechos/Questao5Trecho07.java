/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
String chave = e.cep() + " — " + e.cidade();
if (consultados.putIfAbsent(chave, e) == null) {
    historico.getItems().add(chave);
}
