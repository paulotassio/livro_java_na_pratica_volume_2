/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, menus, tabelas e várias janelas
 * Seção 9.5 — Abrindo e salvando arquivos: JFileChooser
 * Trecho citado no texto do livro: não é um programa completo.
 */
JFileChooser seletor = new JFileChooser();
seletor.setFileFilter(new FileNameExtensionFilter("Planilhas CSV", "csv"));
if (seletor.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
    Path arquivo = seletor.getSelectedFile().toPath();
    // gravar no arquivo, com Files.writeString ou Files.write
}
