/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.3 — Tabelas: TableView
 * Trecho citado no texto do livro: não é um programa completo.
 */
colMedia.setCellFactory(coluna -> new TableCell<>() {
    @Override
    protected void updateItem(Double media, boolean vazia) {
        super.updateItem(media, vazia);
        if (vazia || media == null) {
            setText(null);
            setStyle("");
        } else {
            setText("%.1f".formatted(media));
            setStyle(media < 6 ? "-fx-text-fill: firebrick;" : "");
        }
    }
});
