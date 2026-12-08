/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.1 — Caixas de diálogo prontas: Alert
 * Trecho citado no texto do livro: não é um programa completo.
 */
FileChooser seletor = new FileChooser();
seletor.setTitle("Abrir lista de alunos");
seletor.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivos CSV", "*.csv"));
File arquivo = seletor.showOpenDialog(palco);
if (arquivo != null) {
    List<String> linhas = Files.readAllLines(arquivo.toPath());
    // ...
}
