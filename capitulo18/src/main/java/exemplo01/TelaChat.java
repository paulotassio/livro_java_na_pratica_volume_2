package exemplo01;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.DefaultListModel;
import javax.swing.SwingUtilities;

public class TelaChat extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaChat.class.getName());

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");
    private final DefaultListModel<String> mensagens = new DefaultListModel<>();
    private final DefaultListModel<String> usuarios = new DefaultListModel<>();
    private ClienteChat cliente;

    public TelaChat() {
        initComponents();
        listaMensagens.setModel(mensagens);
        listaUsuarios.setModel(usuarios);
        getRootPane().setDefaultButton(botaoConectar);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        campoServidor = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        campoPorta = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        campoNome = new javax.swing.JTextField();
        botaoConectar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaMensagens = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        listaUsuarios = new javax.swing.JList<>();
        campoTexto = new javax.swing.JTextField();
        botaoEnviar = new javax.swing.JButton();
        rotuloSituacao = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chat — Java na prática");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jLabel1.setText("Servidor:");

        campoServidor.setText("localhost");

        jLabel2.setText("Porta:");

        campoPorta.setText("5000");

        jLabel3.setText("Nome:");

        botaoConectar.setText("Conectar");
        botaoConectar.addActionListener(this::botaoConectarActionPerformed);

        jLabel4.setText("Mensagens");

        jLabel5.setText("Conectados");

        jScrollPane1.setViewportView(listaMensagens);

        jScrollPane2.setViewportView(listaUsuarios);

        campoTexto.setEnabled(false);

        botaoEnviar.setText("Enviar");
        botaoEnviar.setEnabled(false);
        botaoEnviar.addActionListener(this::botaoEnviarActionPerformed);

        rotuloSituacao.setText("Desconectado.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(campoServidor, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(campoPorta, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(campoNome, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoConectar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(campoTexto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(botaoEnviar))
                    .addComponent(rotuloSituacao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(campoServidor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(campoPorta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(campoNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botaoConectar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(campoTexto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botaoEnviar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rotuloSituacao)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void botaoConectarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoConectarActionPerformed
        String nome = campoNome.getText().strip();
        if (!Protocolo.nomeValido(nome)) {
            rotuloSituacao.setText("Escolha um nome de 2 a 15 letras ou números, sem espaços.");
            return;
        }
        try {
            cliente = new ClienteChat();
            cliente.conectar(campoServidor.getText().strip(), Integer.parseInt(campoPorta.getText().strip()),
                    nome, this::receber);
            rotuloSituacao.setText("Conectando...");
        } catch (NumberFormatException e) {
            rotuloSituacao.setText("A porta deve ser um número.");
        } catch (IOException e) {
            rotuloSituacao.setText("Não foi possível conectar: " + e.getMessage());
        }
    }//GEN-LAST:event_botaoConectarActionPerformed

    private void botaoEnviarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoEnviarActionPerformed
        if (!campoTexto.getText().isBlank()) {
            cliente.enviar(campoTexto.getText());
            campoTexto.setText("");
        }
    }//GEN-LAST:event_botaoEnviarActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        desconectar();
    }//GEN-LAST:event_formWindowClosing

    private void receber(Mensagem m) {
        SwingUtilities.invokeLater(() -> {
            String agora = LocalTime.now().format(HORA);
            switch (m.tipo()) {
                case BEMVINDO -> {
                    rotuloSituacao.setText("Conectado como " + m.nome() + ".");
                    botaoConectar.setEnabled(false);
                    habilitarEnvio(true);
                    campoTexto.requestFocus();
                }
                case ERRO -> {
                    rotuloSituacao.setText(m.texto());
                    desconectar();
                }
                case MSG -> mensagens.addElement("[" + agora + "] " + m.nome() + ": " + m.texto());
                case ENTROU -> mensagens.addElement("— " + m.nome() + " entrou na conversa —");
                case SAIU -> {
                    if (m.nome().isEmpty()) {
                        rotuloSituacao.setText("Desconectado.");
                        botaoConectar.setEnabled(true);
                        habilitarEnvio(false);
                        usuarios.clear();
                    } else {
                        mensagens.addElement("— " + m.nome() + " saiu da conversa —");
                    }
                }
                case USUARIOS -> {
                    usuarios.clear();
                    m.usuarios().forEach(usuarios::addElement);
                }
                default -> { }
            }
            listaMensagens.ensureIndexIsVisible(mensagens.size() - 1);
        });
    }

    private void habilitarEnvio(boolean habilitar) {
        campoTexto.setEnabled(habilitar);
        botaoEnviar.setEnabled(habilitar);
        getRootPane().setDefaultButton(habilitar ? botaoEnviar : botaoConectar);
    }

    private void desconectar() {
        if (cliente != null) {
            try {
                cliente.close();
            } catch (IOException e) {
                // nada a fazer: a conexão já estava fechada
            }
            cliente = null;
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
        java.awt.EventQueue.invokeLater(() -> new TelaChat().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoConectar;
    private javax.swing.JButton botaoEnviar;
    private javax.swing.JTextField campoNome;
    private javax.swing.JTextField campoPorta;
    private javax.swing.JTextField campoServidor;
    private javax.swing.JTextField campoTexto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JList<String> listaMensagens;
    private javax.swing.JList<String> listaUsuarios;
    private javax.swing.JLabel rotuloSituacao;
    // End of variables declaration//GEN-END:variables
}
