/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, menus, tabelas e várias janelas
 * Seção 9.3 — Tabelas: JTable
 * Trecho citado no texto do livro: não é um programa completo.
 */
DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
modelo.addRow(new Object[] { "AB123", "Caneta azul", 120, 2.50 }); // acrescenta uma linha
modelo.removeRow(0);                                              // remove a primeira linha
modelo.setRowCount(0);                                            // remove todas as linhas
int linha = tabela.getSelectedRow();                              // linha selecionada, ou -1
Object valor = modelo.getValueAt(linha, 1);                       // valor da coluna 1 da linha
