/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void mostrar(Endereco e) {
    logradouro.setText(e.logradouro());
    bairro.setText(e.bairro());
    cidade.setText(e.cidade());
    uf.setText(e.uf());
    situacao.setText("Endereço de " + e.cep() + ".");
}
