/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
historico.setOnMouseClicked(e -> {
    String item = historico.getSelectionModel().getSelectedItem();
    if (e.getClickCount() == 2 && item != null) {
        mostrar(consultados.get(item));
    }
});
