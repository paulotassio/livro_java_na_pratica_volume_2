/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, menus, tabelas e várias janelas
 * Seção 9.4 — Várias janelas: JDialog Form
 * Trecho citado no texto do livro: não é um programa completo.
 */
DialogoProduto dialogo = new DialogoProduto(this, true);
dialogo.setLocationRelativeTo(this);
dialogo.setVisible(true);
// esta linha só é executada depois que o diálogo modal for fechado
