/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.7 — Outros tipos de evento
 * Trecho citado no texto do livro: não é um programa completo.
 */
lista.setOnMouseClicked(e -> {
    if (e.getClickCount() == 2) {
        abrir(lista.getSelectionModel().getSelectedItem());
    }
});

cena.setOnKeyPressed(e -> {
    if (e.getCode() == KeyCode.ESCAPE) {
        palco.close();
    }
});
