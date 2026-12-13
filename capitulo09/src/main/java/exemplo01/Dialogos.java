package exemplo01;

import javax.swing.JOptionPane;

public class Dialogos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Dialogos.class.getName());

    public Dialogos() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botaoMensagem = new javax.swing.JButton();
        botaoConfirmacao = new javax.swing.JButton();
        botaoEntrada = new javax.swing.JButton();
        botaoOpcoes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Caixas de diálogo");

        botaoMensagem.setText("Mensagem");
        botaoMensagem.addActionListener(this::botaoMensagemActionPerformed);

        botaoConfirmacao.setText("Confirmação");
        botaoConfirmacao.addActionListener(this::botaoConfirmacaoActionPerformed);

        botaoEntrada.setText("Entrada");
        botaoEntrada.addActionListener(this::botaoEntradaActionPerformed);

        botaoOpcoes.setText("Opções");
        botaoOpcoes.addActionListener(this::botaoOpcoesActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botaoMensagem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoConfirmacao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoEntrada)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoOpcoes)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botaoMensagem)
                    .addComponent(botaoConfirmacao)
                    .addComponent(botaoEntrada)
                    .addComponent(botaoOpcoes))
                .addGap(20, 20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void botaoMensagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoMensagemActionPerformed
        JOptionPane.showMessageDialog(this, "O código deve ter duas letras e três números.",
                "Código inválido", JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_botaoMensagemActionPerformed

    private void botaoConfirmacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoConfirmacaoActionPerformed
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir o produto selecionado?",
                "Excluir produto", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (resposta == JOptionPane.YES_OPTION) {
            setTitle("Produto excluído");
        }
    }//GEN-LAST:event_botaoConfirmacaoActionPerformed

    private void botaoEntradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoEntradaActionPerformed
        String nome = JOptionPane.showInputDialog(this, "Qual é o seu nome?");
        if (nome != null && !nome.isBlank()) {
            setTitle("Olá, " + nome.strip() + "!");
        }
    }//GEN-LAST:event_botaoEntradaActionPerformed

    private void botaoOpcoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoOpcoesActionPerformed
        String[] opcoes = { "Pix", "Cartão", "Dinheiro" };
        int escolha = JOptionPane.showOptionDialog(this, "Qual é a forma de pagamento?", "Pagamento",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);
        if (escolha >= 0) {
            setTitle("Pagamento: " + opcoes[escolha]);
        }
    }//GEN-LAST:event_botaoOpcoesActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Dialogos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoConfirmacao;
    private javax.swing.JButton botaoEntrada;
    private javax.swing.JButton botaoMensagem;
    private javax.swing.JButton botaoOpcoes;
    // End of variables declaration//GEN-END:variables
}
