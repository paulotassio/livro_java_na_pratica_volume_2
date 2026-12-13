/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 2
 * No livro: arquivo ImcController.java
 */
package questao2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class ImcController {

    @FXML
    private TextField campoPeso;
    @FXML
    private TextField campoAltura;
    @FXML
    private Label rotuloImc;
    @FXML
    private Label rotuloClassificacao;

    @FXML
    private void calcular() {
        double peso, altura;
        try {
            peso = Double.parseDouble(campoPeso.getText().strip().replace(',', '.'));
            altura = Double.parseDouble(campoAltura.getText().strip().replace(',', '.'));
        } catch (NumberFormatException e) {
            rotuloImc.setText("Peso e altura devem ser números.");
            rotuloClassificacao.setText("");
            return;
        }
        double imc = peso / (altura * altura);
        rotuloImc.setText("IMC: %.1f".formatted(imc));
        String classificacao;
        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25) {
            classificacao = "Peso normal";
        } else if (imc < 30) {
            classificacao = "Sobrepeso";
        } else {
            classificacao = "Obesidade";
        }
        rotuloClassificacao.setText(classificacao);
        rotuloClassificacao.setTextFill(classificacao.equals("Peso normal") ? Color.GREEN : Color.FIREBRICK);
    }
}
