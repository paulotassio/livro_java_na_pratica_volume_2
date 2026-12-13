package exemplo02;

import javax.swing.DefaultComboBoxModel;

public class TelaPedido extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPedido.class.getName());

    public TelaPedido() {
        initComponents();
        comboLanche.setModel(new DefaultComboBoxModel<>(Pedido.LANCHES.keySet().toArray(new String[0])));
        getRootPane().setDefaultButton(botaoCalcular);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoEntrega = new javax.swing.ButtonGroup();
        painelLanche = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        comboLanche = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        spinnerQuantidade = new javax.swing.JSpinner();
        jLabel3 = new javax.swing.JLabel();
        checkBacon = new javax.swing.JCheckBox();
        checkOvo = new javax.swing.JCheckBox();
        checkQueijo = new javax.swing.JCheckBox();
        painelEntrega = new javax.swing.JPanel();
        opcaoRetirar = new javax.swing.JRadioButton();
        opcaoEntregar = new javax.swing.JRadioButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaResumo = new javax.swing.JTextArea();
        botaoCalcular = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pedido da lanchonete");

        painelLanche.setBorder(javax.swing.BorderFactory.createTitledBorder("Lanche"));
        jLabel1.setText("Lanche:");

        comboLanche.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        jLabel2.setText("Quantidade:");

        spinnerQuantidade.setModel(new javax.swing.SpinnerNumberModel(1, 1, 20, 1));

        jLabel3.setText("Adicionais:");

        checkBacon.setText("Bacon (+R$ 4,00)");

        checkOvo.setText("Ovo (+R$ 2,50)");

        checkQueijo.setText("Queijo extra (+R$ 3,00)");


        javax.swing.GroupLayout painelLancheLayout = new javax.swing.GroupLayout(painelLanche);
        painelLanche.setLayout(painelLancheLayout);
        painelLancheLayout.setHorizontalGroup(
            painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelLancheLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painelLancheLayout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboLanche, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(painelLancheLayout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(painelLancheLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(checkBacon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(checkOvo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(checkQueijo)))
                .addContainerGap())
        );
        painelLancheLayout.setVerticalGroup(
            painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelLancheLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(comboLanche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(spinnerQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(painelLancheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(checkBacon)
                    .addComponent(checkOvo)
                    .addComponent(checkQueijo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        painelEntrega.setBorder(javax.swing.BorderFactory.createTitledBorder("Entrega"));
        grupoEntrega.add(opcaoRetirar);
        opcaoRetirar.setSelected(true);
        opcaoRetirar.setText("Retirar no balcão");

        grupoEntrega.add(opcaoEntregar);
        opcaoEntregar.setText("Entregar (+R$ 6,00)");


        javax.swing.GroupLayout painelEntregaLayout = new javax.swing.GroupLayout(painelEntrega);
        painelEntrega.setLayout(painelEntregaLayout);
        painelEntregaLayout.setHorizontalGroup(
            painelEntregaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelEntregaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelEntregaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painelEntregaLayout.createSequentialGroup()
                        .addComponent(opcaoRetirar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(opcaoEntregar)))
                .addContainerGap())
        );
        painelEntregaLayout.setVerticalGroup(
            painelEntregaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelEntregaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelEntregaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(opcaoRetirar)
                    .addComponent(opcaoEntregar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        areaResumo.setColumns(30);
        areaResumo.setEditable(false);
        areaResumo.setRows(5);
        jScrollPane1.setViewportView(areaResumo);

        botaoCalcular.setText("Calcular");
        botaoCalcular.addActionListener(this::botaoCalcularActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(painelLanche, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(painelEntrega, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(botaoCalcular)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(painelLanche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(painelEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botaoCalcular)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void botaoCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoCalcularActionPerformed
        Pedido pedido = new Pedido((String) comboLanche.getSelectedItem(), (int) spinnerQuantidade.getValue());
        if (checkBacon.isSelected()) {
            pedido.adicionar("Bacon");
        }
        if (checkOvo.isSelected()) {
            pedido.adicionar("Ovo");
        }
        if (checkQueijo.isSelected()) {
            pedido.adicionar("Queijo extra");
        }
        pedido.setEntrega(opcaoEntregar.isSelected());
        areaResumo.setText(pedido.resumo());
    }//GEN-LAST:event_botaoCalcularActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TelaPedido().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaResumo;
    private javax.swing.JButton botaoCalcular;
    private javax.swing.JCheckBox checkBacon;
    private javax.swing.JCheckBox checkOvo;
    private javax.swing.JCheckBox checkQueijo;
    private javax.swing.JComboBox<String> comboLanche;
    private javax.swing.ButtonGroup grupoEntrega;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton opcaoEntregar;
    private javax.swing.JRadioButton opcaoRetirar;
    private javax.swing.JPanel painelEntrega;
    private javax.swing.JPanel painelLanche;
    private javax.swing.JSpinner spinnerQuantidade;
    // End of variables declaration//GEN-END:variables
}
