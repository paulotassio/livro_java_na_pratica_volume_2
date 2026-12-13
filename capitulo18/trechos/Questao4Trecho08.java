/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 4
 * Trecho citado no texto do livro: não é um programa completo.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.SwingConstants;

public class RenderizadorDeMensagens extends DefaultListCellRenderer {

    private final String meuNome;

    public RenderizadorDeMensagens(String meuNome) {
        this.meuNome = meuNome;
    }

    @Override
    public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
            boolean selecionado, boolean comFoco) {
        JLabel rotulo = (JLabel) super.getListCellRendererComponent(lista, valor, indice, selecionado, comFoco);
        Mensagem m = (Mensagem) valor;
        rotulo.setOpaque(true);
        switch (m.tipo()) {
            case MSG -> {
                boolean minha = m.nome().equals(meuNome);
                rotulo.setText(minha ? m.texto() : m.nome() + ": " + m.texto());
                rotulo.setHorizontalAlignment(minha ? SwingConstants.RIGHT : SwingConstants.LEFT);
                rotulo.setBackground(minha ? new Color(0xDC, 0xF8, 0xC6) : Color.WHITE);
            }
            case ENTROU, SAIU -> {
                rotulo.setText(m.nome() + (m.tipo() == Mensagem.Tipo.ENTROU ? " entrou na conversa" : " saiu da conversa"));
                rotulo.setHorizontalAlignment(SwingConstants.CENTER);
                rotulo.setForeground(Color.GRAY);
                rotulo.setBackground(Color.WHITE);
            }
            default -> rotulo.setText(m.texto());
        }
        return rotulo;
    }
}
