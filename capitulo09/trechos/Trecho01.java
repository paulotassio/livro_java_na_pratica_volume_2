/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.1 — Caixas de diálogo prontas: Alert
 * Trecho citado no texto do livro: não é um programa completo.
 */
ButtonType salvar = new ButtonType("Salvar");
ButtonType descartar = new ButtonType("Não salvar");
Alert alerta = new Alert(Alert.AlertType.WARNING, "O documento foi alterado.", salvar, descartar, ButtonType.CANCEL);
alerta.showAndWait().ifPresent(botao -> {
    if (botao == salvar) {
        gravar();
    } else if (botao == descartar) {
        palco.close();
    }
});
