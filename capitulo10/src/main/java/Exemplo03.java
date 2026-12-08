/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Seção 10.4 — Diálogos e tabelas
 */
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

void main() throws Exception {
    UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    SwingUtilities.invokeLater(() -> {
        DefaultTableModel modelo = new DefaultTableModel(new Object[] {"Aluno", "Nota"}, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        modelo.addRow(new Object[] {"Ana Souza", 8.5});
        modelo.addRow(new Object[] {"Bruno Lima", 6.0});
        modelo.addRow(new Object[] {"Carla Dias", 9.5});

        JTable tabela = new JTable(modelo);
        tabela.setName("tabela");
        tabela.setAutoCreateRowSorter(true);
        JLabel total = new JLabel();
        total.setName("total");
        Runnable atualizarTotal = () -> total.setText(modelo.getRowCount() + " aluno(s)");
        atualizarTotal.run();

        JTextField nome = new JTextField(14);
        nome.setName("nome");
        JTextField nota = new JTextField(4);
        nota.setName("nota");
        JButton incluir = new JButton("Incluir");
        JButton excluir = new JButton("Excluir");
        JFrame janela = new JFrame("Notas");

        incluir.addActionListener(e -> {
            try {
                double n = Double.parseDouble(nota.getText().strip().replace(',', '.'));
                modelo.addRow(new Object[] {nome.getText().strip(), n});
                atualizarTotal.run();
                nome.setText("");
                nota.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janela, "Nota inválida.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        excluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha < 0) {
                JOptionPane.showMessageDialog(janela, "Selecione um aluno na tabela.");
                return;
            }
            int linhaDoModelo = tabela.convertRowIndexToModel(linha);
            String aluno = (String) modelo.getValueAt(linhaDoModelo, 0);
            int resposta = JOptionPane.showConfirmDialog(janela, "Excluir " + aluno + "?",
                    "Confirmação", JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                modelo.removeRow(linhaDoModelo);
                atualizarTotal.run();
            }
        });

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formulario.add(new JLabel("Aluno:"));
        formulario.add(nome);
        formulario.add(new JLabel("Nota:"));
        formulario.add(nota);
        formulario.add(incluir);

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.add(total, BorderLayout.WEST);
        rodape.add(excluir, BorderLayout.EAST);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(formulario, BorderLayout.NORTH);
        raiz.add(new JScrollPane(tabela), BorderLayout.CENTER);
        raiz.add(rodape, BorderLayout.SOUTH);

        janela.setContentPane(raiz);
        janela.setSize(460, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
