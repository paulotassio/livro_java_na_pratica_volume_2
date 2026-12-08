/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Seção 10.5 — O editor visual do NetBeans
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void botaoCalcularActionPerformed(java.awt.event.ActionEvent evt) {
    try {
        double peso = Double.parseDouble(campoPeso.getText().strip().replace(',', '.'));
        double altura = Double.parseDouble(campoAltura.getText().strip().replace(',', '.'));
        double imc = peso / (altura * altura);
        rotuloResultado.setText("IMC: %.1f — %s".formatted(imc, classificar(imc)));
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Digite números válidos, como 72,5 e 1,75.",
                "Erro", JOptionPane.ERROR_MESSAGE);
    }
}

private String classificar(double imc) {
    if (imc < 18.5) {
        return "abaixo do peso";
    } else if (imc < 25) {
        return "peso normal";
    } else if (imc < 30) {
        return "sobrepeso";
    }
    return "obesidade";
}
