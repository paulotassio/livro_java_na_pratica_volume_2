package questao4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class JanelaEstoque extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaEstoque.class.getName());

    private final Estoque estoque = new Estoque();

    public JanelaEstoque() {
        initComponents();
        estoque.incluir(new Produto("CA001", "Caneta azul", 120, 2.50));
        estoque.incluir(new Produto("CD010", "Caderno espiral", 35, 24.90));
        estoque.incluir(new Produto("LP002", "Lápis preto", 0, 1.20));
        estoque.incluir(new Produto("MC050", "Mochila escolar", 8, 129.00));
        atualizarTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        botaoNovo = new javax.swing.JButton();
        botaoEditar = new javax.swing.JButton();
        botaoExcluir = new javax.swing.JButton();
        rotuloStatus = new javax.swing.JLabel();
        barraDeMenus = new javax.swing.JMenuBar();
        menuArquivo = new javax.swing.JMenu();
        itemNovo = new javax.swing.JMenuItem();
        itemExportar = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        itemSair = new javax.swing.JMenuItem();
        menuProduto = new javax.swing.JMenu();
        itemEditar = new javax.swing.JMenuItem();
        itemExcluir = new javax.swing.JMenuItem();
        menuRelatorio = new javax.swing.JMenu();
        itemEmFalta = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Controle de estoque");

        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome", "Quantidade", "Preço", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabela.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tabela);

        botaoNovo.setText("Novo…");
        botaoNovo.addActionListener(this::botaoNovoActionPerformed);

        botaoEditar.setText("Editar…");
        botaoEditar.addActionListener(this::botaoEditarActionPerformed);

        botaoExcluir.setText("Excluir");
        botaoExcluir.addActionListener(this::botaoExcluirActionPerformed);

        rotuloStatus.setText("");

        menuArquivo.setText("Arquivo");
        itemNovo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemNovo.setText("Novo produto…");
        itemNovo.addActionListener(this::itemNovoActionPerformed);
        menuArquivo.add(itemNovo);

        itemExportar.setText("Exportar CSV…");
        itemExportar.addActionListener(this::itemExportarActionPerformed);
        menuArquivo.add(itemExportar);

        menuArquivo.add(jSeparator1);
        itemSair.setText("Sair");
        itemSair.addActionListener(this::itemSairActionPerformed);
        menuArquivo.add(itemSair);

        barraDeMenus.add(menuArquivo);

        menuProduto.setText("Produto");
        itemEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemEditar.setText("Editar…");
        itemEditar.addActionListener(this::itemEditarActionPerformed);
        menuProduto.add(itemEditar);

        itemExcluir.setText("Excluir");
        itemExcluir.addActionListener(this::itemExcluirActionPerformed);
        menuProduto.add(itemExcluir);

        barraDeMenus.add(menuProduto);

        menuRelatorio.setText("Relatório");
        itemEmFalta.setText("Produtos em falta…");
        itemEmFalta.addActionListener(this::itemEmFaltaActionPerformed);
        menuRelatorio.add(itemEmFalta);

        barraDeMenus.add(menuRelatorio);

        setJMenuBar(barraDeMenus);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botaoNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoExcluir))
                    .addComponent(rotuloStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botaoNovo)
                    .addComponent(botaoEditar)
                    .addComponent(botaoExcluir))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rotuloStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void botaoNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoNovoActionPerformed
        novo();
    }//GEN-LAST:event_botaoNovoActionPerformed

    private void botaoEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoEditarActionPerformed
        editar();
    }//GEN-LAST:event_botaoEditarActionPerformed

    private void botaoExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoExcluirActionPerformed
        excluir();
    }//GEN-LAST:event_botaoExcluirActionPerformed

    private void itemNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNovoActionPerformed
        novo();
    }//GEN-LAST:event_itemNovoActionPerformed

    private void itemExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemExportarActionPerformed
        JFileChooser seletor = new JFileChooser();
        seletor.setFileFilter(new FileNameExtensionFilter("Planilhas CSV", "csv"));
        if (seletor.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path arquivo = seletor.getSelectedFile().toPath();
        List<String> linhas = new ArrayList<>();
        linhas.add("codigo;nome;quantidade;preco");
        for (Produto p : estoque.getProdutos()) {
            linhas.add("%s;%s;%d;%.2f".formatted(p.codigo(), p.nome(), p.quantidade(), p.preco()));
        }
        try {
            Files.write(arquivo, linhas);
            JOptionPane.showMessageDialog(this, linhas.size() - 1 + " produtos exportados para " + arquivo.getFileName() + ".");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível gravar o arquivo: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_itemExportarActionPerformed

    private void itemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSairActionPerformed
        dispose();
    }//GEN-LAST:event_itemSairActionPerformed

    private void itemEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEditarActionPerformed
        editar();
    }//GEN-LAST:event_itemEditarActionPerformed

    private void itemExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemExcluirActionPerformed
        excluir();
    }//GEN-LAST:event_itemExcluirActionPerformed

    private void itemEmFaltaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEmFaltaActionPerformed
        DialogoEmFalta dialogo = new DialogoEmFalta(this, false);
        dialogo.mostrar(estoque.getProdutos());
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
    }//GEN-LAST:event_itemEmFaltaActionPerformed

    private void atualizarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
        modelo.setRowCount(0);
        for (Produto p : estoque.getProdutos()) {
            modelo.addRow(new Object[] {
                p.codigo(), p.nome(), p.quantidade(), "R$ %.2f".formatted(p.preco()), "R$ %.2f".formatted(p.valorTotal())
            });
        }
        rotuloStatus.setText("%d produtos — valor total em estoque: R$ %,.2f".formatted(
                estoque.getProdutos().size(), estoque.valorTotal()));
    }

    private Produto produtoSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return null;
        }
        String codigo = (String) tabela.getModel().getValueAt(tabela.convertRowIndexToModel(linha), 0);
        return estoque.buscar(codigo);
    }

    private void novo() {
        DialogoProduto dialogo = new DialogoProduto(this, true);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        Produto p = dialogo.getProduto();
        if (p != null) {
            try {
                estoque.incluir(p);
                atualizarTabela();
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editar() {
        Produto atual = produtoSelecionado();
        if (atual == null) {
            return;
        }
        DialogoProduto dialogo = new DialogoProduto(this, true);
        dialogo.editar(atual);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        Produto p = dialogo.getProduto();
        if (p != null) {
            estoque.substituir(p);
            atualizarTabela();
        }
    }

    private void excluir() {
        Produto p = produtoSelecionado();
        if (p == null) {
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Excluir o produto “" + p.nome() + "”?",
                "Excluir produto", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (resposta == JOptionPane.YES_OPTION) {
            estoque.excluir(p.codigo());
            atualizarTabela();
        }
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new JanelaEstoque().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraDeMenus;
    private javax.swing.JButton botaoEditar;
    private javax.swing.JButton botaoExcluir;
    private javax.swing.JButton botaoNovo;
    private javax.swing.JMenuItem itemEditar;
    private javax.swing.JMenuItem itemEmFalta;
    private javax.swing.JMenuItem itemExcluir;
    private javax.swing.JMenuItem itemExportar;
    private javax.swing.JMenuItem itemNovo;
    private javax.swing.JMenuItem itemSair;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JMenu menuArquivo;
    private javax.swing.JMenu menuProduto;
    private javax.swing.JMenu menuRelatorio;
    private javax.swing.JLabel rotuloStatus;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables
}
