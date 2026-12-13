/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void mostrar(Endereco e) {
    campoLogradouro.setText(e.logradouro());
    campoBairro.setText(e.bairro());
    campoCidade.setText(e.cidade());
    campoUf.setText(e.uf());
    rotuloSituacao.setText("Endereço de " + e.cep() + ".");
}
