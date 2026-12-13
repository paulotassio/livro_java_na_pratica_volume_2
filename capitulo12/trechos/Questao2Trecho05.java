/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
private final UsuarioDAO dao = new UsuarioDAO();
private int idUsuario;

public void iniciar(int idUsuario) {
    this.idUsuario = idUsuario;
}

private void botaoSalvarActionPerformed(java.awt.event.ActionEvent evt) {
    String nova = new String(campoNova.getPassword());
    if (!nova.equals(new String(campoConfirmacao.getPassword()))) {
        rotuloAviso.setText("As senhas digitadas são diferentes.");
        return;
    }
    try {
        dao.alterarSenha(idUsuario, nova);
        JOptionPane.showMessageDialog(this, "Senha alterada.");
        dispose();
    } catch (IllegalArgumentException | DAOException e) {
        rotuloAviso.setText(e.getMessage());
    }
}

private void botaoCancelarActionPerformed(java.awt.event.ActionEvent evt) {
    dispose();
}
