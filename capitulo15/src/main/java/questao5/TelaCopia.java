package questao5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import javax.swing.SwingWorker;

public class TelaCopia extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCopia.class.getName());

    private final Path origem = Path.of("teste-50mb.bin");
    private CopiaDeArquivo tarefa;

    public TelaCopia() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        barra = new javax.swing.JProgressBar();
        rotuloMensagem = new javax.swing.JLabel();
        botaoCopiar = new javax.swing.JButton();
        botaoCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cópia de arquivo");

        rotuloMensagem.setText("Pronto para copiar.");

        botaoCopiar.setText("Copiar");
        botaoCopiar.addActionListener(this::botaoCopiarActionPerformed);

        botaoCancelar.setText("Cancelar");
        botaoCancelar.setEnabled(false);
        botaoCancelar.addActionListener(this::botaoCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barra, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rotuloMensagem, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botaoCopiar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoCancelar)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(barra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rotuloMensagem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botaoCopiar)
                    .addComponent(botaoCancelar))
                .addGap(20, 20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void botaoCopiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoCopiarActionPerformed
        try {
            if (!Files.exists(origem)) {
                byte[] dados = new byte[50 * 1024 * 1024];
                new Random(1).nextBytes(dados);
                Files.write(origem, dados);
            }
        } catch (IOException e) {
            rotuloMensagem.setText("Não foi possível criar o arquivo de teste.");
            return;
        }
        tarefa = new CopiaDeArquivo(origem, Path.of("copia.bin"));
        tarefa.addPropertyChangeListener(evento -> {
            if (evento.getPropertyName().equals("progress")) {
                barra.setValue((Integer) evento.getNewValue());
                rotuloMensagem.setText(evento.getNewValue() + "% copiado");
            } else if (evento.getNewValue() == SwingWorker.StateValue.DONE) {
                botaoCopiar.setEnabled(true);
                botaoCancelar.setEnabled(false);
                if (tarefa.isCancelled()) {
                    rotuloMensagem.setText("Cópia cancelada.");
                }
            }
        });
        botaoCopiar.setEnabled(false);
        botaoCancelar.setEnabled(true);
        tarefa.execute();
    }//GEN-LAST:event_botaoCopiarActionPerformed

    private void botaoCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoCancelarActionPerformed
        tarefa.cancel(false);
    }//GEN-LAST:event_botaoCancelarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TelaCopia().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barra;
    private javax.swing.JButton botaoCancelar;
    private javax.swing.JButton botaoCopiar;
    private javax.swing.JLabel rotuloMensagem;
    // End of variables declaration//GEN-END:variables
}
