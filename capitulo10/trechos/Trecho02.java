/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Seção 10.4 — Diálogos e tabelas
 * Trecho citado no texto do livro: não é um programa completo.
 */
JOptionPane.showMessageDialog(janela, "Cadastro salvo com sucesso.");
JOptionPane.showMessageDialog(janela, "Informe o nome.", "Erro", JOptionPane.ERROR_MESSAGE);

int resposta = JOptionPane.showConfirmDialog(janela, "Excluir o registro?", "Confirmação",
        JOptionPane.YES_NO_OPTION);
if (resposta == JOptionPane.YES_OPTION) {
    excluir();
}

String nome = JOptionPane.showInputDialog(janela, "Nome do arquivo:");
