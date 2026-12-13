package questao2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class BlocoDeNotas extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BlocoDeNotas.class.getName());

    private final JFileChooser seletor = new JFileChooser();
    private boolean modificado = false;

    public BlocoDeNotas() {
        initComponents();
        seletor.setFileFilter(new FileNameExtensionFilter("Arquivos de texto", "txt"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        areaTexto = new javax.swing.JTextArea();
        barraDeMenus = new javax.swing.JMenuBar();
        menuArquivo = new javax.swing.JMenu();
        itemNovo = new javax.swing.JMenuItem();
        itemAbrir = new javax.swing.JMenuItem();
        itemSalvar = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        itemSair = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Bloco de notas");

        areaTexto.setColumns(50);
        areaTexto.setLineWrap(true);
        areaTexto.setRows(12);
        areaTexto.setWrapStyleWord(true);
        areaTexto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                areaTextoKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(areaTexto);

        menuArquivo.setText("Arquivo");
        itemNovo.setText("Novo");
        itemNovo.addActionListener(this::itemNovoActionPerformed);
        menuArquivo.add(itemNovo);

        itemAbrir.setText("Abrir…");
        itemAbrir.addActionListener(this::itemAbrirActionPerformed);
        menuArquivo.add(itemAbrir);

        itemSalvar.setText("Salvar…");
        itemSalvar.addActionListener(this::itemSalvarActionPerformed);
        menuArquivo.add(itemSalvar);

        menuArquivo.add(jSeparator1);
        itemSair.setText("Sair");
        itemSair.addActionListener(this::itemSairActionPerformed);
        menuArquivo.add(itemSair);

        barraDeMenus.add(menuArquivo);

        setJMenuBar(barraDeMenus);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void areaTextoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_areaTextoKeyReleased
        modificado = true;
    }//GEN-LAST:event_areaTextoKeyReleased

    private void itemNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNovoActionPerformed
        if (podeDescartar()) {
            areaTexto.setText("");
            setTitle("Bloco de notas");
            modificado = false;
        }
    }//GEN-LAST:event_itemNovoActionPerformed

    private void itemAbrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAbrirActionPerformed
        if (seletor.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            Path arquivo = seletor.getSelectedFile().toPath();
            try {
                areaTexto.setText(Files.readString(arquivo));
                setTitle(arquivo.getFileName() + " — Bloco de notas");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Não foi possível abrir o arquivo: " + e.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_itemAbrirActionPerformed

    private void itemSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalvarActionPerformed
        salvar();
    }//GEN-LAST:event_itemSalvarActionPerformed

    private void itemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSairActionPerformed
        if (podeDescartar()) {
            dispose();
        }
    }//GEN-LAST:event_itemSairActionPerformed

    private boolean salvar() {
        if (seletor.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return false;
        }
        Path arquivo = seletor.getSelectedFile().toPath();
        if (!arquivo.toString().endsWith(".txt")) {
            arquivo = Path.of(arquivo + ".txt");
        }
        try {
            Files.writeString(arquivo, areaTexto.getText());
            setTitle(arquivo.getFileName() + " — Bloco de notas");
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível salvar o arquivo: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private boolean podeDescartar() {
        if (!modificado) {
            return true;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "O texto foi alterado e não foi salvo. Deseja descartar as alterações?",
                "Bloco de notas", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        return resposta == JOptionPane.YES_OPTION;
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
        java.awt.EventQueue.invokeLater(() -> new BlocoDeNotas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaTexto;
    private javax.swing.JMenuBar barraDeMenus;
    private javax.swing.JMenuItem itemAbrir;
    private javax.swing.JMenuItem itemNovo;
    private javax.swing.JMenuItem itemSair;
    private javax.swing.JMenuItem itemSalvar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JMenu menuArquivo;
    // End of variables declaration//GEN-END:variables
}
